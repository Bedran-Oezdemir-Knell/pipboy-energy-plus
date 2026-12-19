package com.example.pipboyenergy

import android.graphics.Color as AndroidColor
import android.media.MediaPlayer
import android.os.Bundle
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.ui.components.DailyLpCheckinDialog
import com.example.pipboyenergy.ui.components.PipboyTabBar
import com.example.pipboyenergy.ui.components.PipboyTopHeader
import com.example.pipboyenergy.ui.components.ScanlineOverlay
import com.example.pipboyenergy.ui.components.TerminalHackingDialog
import com.example.pipboyenergy.ui.components.VaultTecSplashScreen
import com.example.pipboyenergy.ui.components.WelcomeLoginDialog
import com.example.pipboyenergy.ui.screens.DataScreen
import com.example.pipboyenergy.ui.screens.ItemsScreen
import com.example.pipboyenergy.ui.screens.QuestsScreen
import com.example.pipboyenergy.ui.screens.SettingsScreen
import com.example.pipboyenergy.ui.screens.StatScreen
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyEnergyTheme
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.viewmodel.PipboyViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: PipboyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = FrameLayout(this).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val composeView = ComposeView(this).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val uiState by viewModel.uiState.collectAsState()
                var isLoading by remember { mutableStateOf(true) }
                val context = LocalContext.current
                var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

                // Manage Atomic Siren Sound Loop when Alarm is triggered (seeks to second 4 to skip silence!)
                LaunchedEffect(uiState.isAlarmActive) {
                    if (uiState.isAlarmActive) {
                        try {
                            mediaPlayer?.release()
                            mediaPlayer = MediaPlayer.create(context, R.raw.siren).apply {
                                isLooping = true
                                seekTo(4000) // Skip first 4 quiet seconds!
                                start()
                            }
                        } catch (_: Exception) {}
                    } else {
                        try {
                            mediaPlayer?.stop()
                            mediaPlayer?.release()
                        } catch (_: Exception) {}
                        mediaPlayer = null
                    }
                }

                DisposableEffect(Unit) {
                    onDispose {
                        try {
                            mediaPlayer?.stop()
                            mediaPlayer?.release()
                        } catch (_: Exception) {}
                        mediaPlayer = null
                    }
                }

                // Dynamic background color matching active theme
                val rootBgColor = when (uiState.themeStyle) {
                    PipboyThemeStyle.GREEN -> AndroidColor.parseColor("#0E381A")
                    PipboyThemeStyle.CUSTOM -> AndroidColor.rgb(
                        (uiState.customR * 0.15f).toInt().coerceIn(5, 50),
                        (uiState.customG * 0.15f).toInt().coerceIn(5, 50),
                        (uiState.customB * 0.15f).toInt().coerceIn(5, 50)
                    )
                }
                rootLayout.setBackgroundColor(rootBgColor)

                val pagerState = rememberPagerState(
                    initialPage = PipboyTab.entries.indexOf(uiState.selectedTab).coerceAtLeast(0),
                    pageCount = { PipboyTab.entries.size }
                )
                val coroutineScope = rememberCoroutineScope()

                // Clean single-direction Sync: update ViewModel ONLY when Pager has fully settled!
                LaunchedEffect(pagerState) {
                    snapshotFlow { pagerState.settledPage }.collect { settledPage ->
                        val targetTab = PipboyTab.entries[settledPage]
                        if (uiState.selectedTab != targetTab) {
                            viewModel.selectTab(targetTab)
                        }
                    }
                }

                PipboyEnergyTheme(
                    themeStyle = uiState.themeStyle,
                    customR = uiState.customR,
                    customG = uiState.customG,
                    customB = uiState.customB
                ) {
                    if (isLoading) {
                        VaultTecSplashScreen(
                            isEnglish = uiState.isEnglish,
                            onLoadingFinished = { isLoading = false }
                        )
                    } else {
                        val pipboyColors = LocalPipboyColors.current

                        Scaffold(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(pipboyColors.background),
                            containerColor = pipboyColors.background
                        ) { innerPadding ->
                            ScanlineOverlay(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    // Top Pip-Boy Status Header (AP removed, LVL centered)
                                    PipboyTopHeader(
                                        userName = uiState.userName,
                                        vaultNumber = uiState.vaultNumber,
                                        currentHp = uiState.currentHp,
                                        maxHp = uiState.maxHp,
                                        level = uiState.level,
                                        caps = uiState.caps,
                                        lowEnergyMode = uiState.lowEnergyMode,
                                        isEnglish = uiState.isEnglish,
                                        onToggleLowEnergy = { viewModel.toggleLowEnergyMode() }
                                    )

                                    // Top Navigation Tab Bar (STAT / QUESTS / DATA / ITEMS / SETTINGS)
                                    PipboyTabBar(
                                        selectedTab = PipboyTab.entries[pagerState.settledPage],
                                        onTabSelected = { tab ->
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(tab.ordinal)
                                            }
                                        }
                                    )

                                    // Horizontal Pager for smooth left/right swiping between tabs
                                    HorizontalPager(
                                        state = pagerState,
                                        modifier = Modifier.weight(1f)
                                    ) { page ->
                                        Box(modifier = Modifier.fillMaxSize()) {
                                            when (PipboyTab.entries[page]) {
                                                PipboyTab.STAT -> StatScreen(
                                                    currentHp = uiState.currentHp,
                                                    maxHp = uiState.maxHp,
                                                    lowEnergyMode = uiState.lowEnergyMode,
                                                    isEnglish = uiState.isEnglish,
                                                    onToggleLowEnergy = { viewModel.toggleLowEnergyMode() }
                                                )
                                                PipboyTab.QUESTS -> QuestsScreen(
                                                    quests = uiState.quests,
                                                    currentAp = uiState.currentAp,
                                                    lowEnergyMode = uiState.lowEnergyMode,
                                                    isEnglish = uiState.isEnglish,
                                                    onStartTimer = { viewModel.startQuestTimer(it) },
                                                    onStopTimer = { viewModel.stopQuestTimer(it) },
                                                    onPauseTimer = { viewModel.pauseQuestTimer(it) },
                                                    onTickTimers = { viewModel.tickQuestTimers() },
                                                    onCompleteQuestWithEffort = { quest, effort -> viewModel.completeQuestWithEffort(quest, effort) },
                                                    onUncompleteQuest = { viewModel.uncompleteQuest(it) },
                                                    onDeleteQuest = { viewModel.deleteQuest(it) },
                                                    onToggleEssential = { viewModel.toggleQuestEssential(it) },
                                                    onToggleMicroStepCompleted = { quest, step -> viewModel.toggleMicroStepCompleted(quest, step) },
                                                    onAddQuest = { viewModel.addQuest(it) }
                                                )
                                                PipboyTab.DATA -> DataScreen(
                                                    moodLogs = uiState.moodLogs,
                                                    journalEntries = uiState.journalEntries,
                                                    isEnglish = uiState.isEnglish,
                                                    onAddMoodLog = { viewModel.addMoodLog(it) },
                                                    onAddJournalEntry = { viewModel.addJournalEntry(it) }
                                                )
                                                PipboyTab.ITEMS -> ItemsScreen(
                                                    caps = uiState.caps,
                                                    rewards = uiState.rewards,
                                                    survivalHabits = uiState.survivalHabits,
                                                    isEnglish = uiState.isEnglish,
                                                    onToggleSurvivalHabit = { viewModel.toggleSurvivalHabitCompleted(it) },
                                                    onAddSurvivalHabit = { viewModel.addSurvivalHabit(it) },
                                                    onDeleteSurvivalHabit = { viewModel.deleteSurvivalHabit(it) },
                                                    onClaimReward = { viewModel.claimReward(it) },
                                                    onAddReward = { viewModel.addReward(it) },
                                                    onDeleteReward = { viewModel.deleteReward(it) },
                                                    onTriggerAlarm = { viewModel.triggerAlarm() },
                                                    onTickRewardTimers = { viewModel.tickRewardTimers() },
                                                    onHealHp = { viewModel.healHp(it) }
                                                )
                                                PipboyTab.SETTINGS -> SettingsScreen(
                                                    currentThemeStyle = uiState.themeStyle,
                                                    isEnglish = uiState.isEnglish,
                                                    selectedCountry = uiState.selectedCountry,
                                                    customR = uiState.customR,
                                                    customG = uiState.customG,
                                                    customB = uiState.customB,
                                                    userName = uiState.userName,
                                                    vaultNumber = uiState.vaultNumber,
                                                    onToggleLanguage = { viewModel.toggleLanguage() },
                                                    onUpdateCountry = { viewModel.updateCountry(it) },
                                                    onSaveRgbTheme = { r, g, b -> viewModel.saveRgbThemeOnly(r, g, b) },
                                                    onUpdateProfile = { name, vault -> viewModel.updateProfile(name, vault) },
                                                    onExportBackup = { viewModel.exportBackupJson() },
                                                    onLogout = { viewModel.logout() },
                                                    onClearData = { viewModel.clearAllData() }
                                                )
                                            }
                                        }
                                    }
                                }

                                // Welcome Login Screen for non-logged in users
                                if (!uiState.isLoggedIn) {
                                    WelcomeLoginDialog(
                                        initialName = uiState.userName,
                                        initialVault = uiState.vaultNumber,
                                        initialCountry = uiState.selectedCountry,
                                        isEnglish = uiState.isEnglish,
                                        onLogin = { name, vault, country -> viewModel.login(name, vault, country) }
                                    )
                                }

                                // Daily LP Check-in Dialog (Prompts user every new day on first app launch!)
                                if (uiState.isLoggedIn && uiState.isDailyCheckinNeeded) {
                                    DailyLpCheckinDialog(
                                        isEnglish = uiState.isEnglish,
                                        onConfirmLp = { startingLp -> viewModel.confirmDailyLpCheckin(startingLp) }
                                    )
                                }

                                // Fallout Terminal Hacking Minigame Overlay when Siren Alarm is Active!
                                if (uiState.isAlarmActive) {
                                    TerminalHackingDialog(
                                        isEnglish = uiState.isEnglish,
                                        onSolveMinigame = { viewModel.stopAlarm() }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        rootLayout.addView(composeView)
        setContentView(rootLayout)
    }
}
