package com.example.pipboyenergy

import android.graphics.Color as AndroidColor
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.compose.BackHandler
import androidx.activity.viewModels
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.data.model.tutorialTabForStep
import com.example.pipboyenergy.ui.components.DailyLpCheckinDialog
import com.example.pipboyenergy.ui.components.DialogHeader
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.DataTabLockScreen
import com.example.pipboyenergy.ui.components.PipboyTabBar
import com.example.pipboyenergy.ui.components.PipboyTopHeader
import com.example.pipboyenergy.ui.components.ScanlineOverlay
import com.example.pipboyenergy.ui.components.TerminalHackingDialog
import com.example.pipboyenergy.ui.components.TutorialOverlay
import com.example.pipboyenergy.ui.components.LocalTutorialTargetBounds
import com.example.pipboyenergy.ui.components.TutorialTargetBounds
import com.example.pipboyenergy.ui.components.VaultTecSplashScreen
import com.example.pipboyenergy.ui.components.WelcomeLoginDialog
import com.example.pipboyenergy.ui.screens.DataScreen
import com.example.pipboyenergy.ui.screens.FocusScreen
import com.example.pipboyenergy.ui.screens.ItemsScreen
import com.example.pipboyenergy.ui.screens.QuestsScreen
import com.example.pipboyenergy.ui.screens.SettingsScreen
import com.example.pipboyenergy.ui.screens.StatScreen
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyEnergyTheme
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.viewmodel.PipboyViewModel
import kotlinx.coroutines.launch

class MainActivity : FragmentActivity() {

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
                var showSettings by remember { mutableStateOf(false) }
                var dataTabUnlocked by remember { mutableStateOf(false) }
                var dataLockError by remember { mutableStateOf<String?>(null) }
                val context = LocalContext.current
                var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
                val strings = PipboyStrings(uiState.isEnglish, uiState.selectedCountry)
                val promptInfo = remember(uiState.isEnglish) {
                    val builder = BiometricPrompt.PromptInfo.Builder()
                        .setTitle(strings.logLockPromptTitle)
                        .setSubtitle(strings.logLockPromptSubtitle)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                        builder.setAllowedAuthenticators(
                            BiometricManager.Authenticators.BIOMETRIC_STRONG or
                                BiometricManager.Authenticators.DEVICE_CREDENTIAL
                        )
                    } else {
                        builder.setDeviceCredentialAllowed(true)
                    }
                    builder.build()
                }
                val biometricPrompt = remember {
                    BiometricPrompt(
                        this@MainActivity,
                        ContextCompat.getMainExecutor(this@MainActivity),
                        object : BiometricPrompt.AuthenticationCallback() {
                            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                                dataTabUnlocked = true
                                dataLockError = null
                            }

                            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                                dataLockError = errString.toString()
                            }

                            override fun onAuthenticationFailed() {
                                dataLockError = strings.logLockRequiredDescription
                            }
                        }
                    )
                }

                LaunchedEffect(uiState.selectedTab, uiState.logLockEnabled) {
                    if (uiState.selectedTab != PipboyTab.DATA) {
                        dataTabUnlocked = false
                        dataLockError = null
                    } else if (uiState.logLockEnabled && !dataTabUnlocked) {
                        dataLockError = null
                        biometricPrompt.authenticate(promptInfo)
                    }
                }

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

                LaunchedEffect(uiState.showTutorial, uiState.tutorialStep) {
                    if (uiState.showTutorial) {
                        val targetPage = tutorialTabForStep(uiState.tutorialStep).ordinal
                        if (targetPage in 0 until pagerState.pageCount) {
                            pagerState.animateScrollToPage(targetPage)
                        }
                    }
                    showSettings = uiState.showTutorial && uiState.tutorialStep == 9
                    if (uiState.showTutorial && uiState.tutorialStep != 9 && showSettings) {
                        showSettings = false
                    }
                }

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
                    appFont = uiState.appFont,
                    appFontScale = uiState.appFontScale,
                    customR = uiState.customR,
                    customG = uiState.customG,
                    customB = uiState.customB
                ) {
                    val tutorialTargetBounds = remember { TutorialTargetBounds() }
                    CompositionLocalProvider(
                        LocalTutorialTargetBounds provides tutorialTargetBounds
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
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
                                    // Top Pip-Boy Status Header
                                    PipboyTopHeader(
                                        userName = uiState.userName,
                                        vaultNumber = uiState.vaultNumber,
                                        currentHp = uiState.currentHp,
                                        maxHp = uiState.maxHp,
                                        level = uiState.level,
                                        xp = uiState.xp,
                                        xpForNextLevel = 100,
                                        xpProgress = (uiState.xp.coerceAtLeast(0) % 100).toFloat() / 100f,
                                        caps = uiState.caps,
                                        lowEnergyMode = uiState.lowEnergyMode,
                                        isEnglish = uiState.isEnglish,
                                        onToggleLowEnergy = { viewModel.toggleLowEnergyMode() },
                                        onOpenSettings = { showSettings = true },
                                        tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                                    )

                                    // Top Navigation Tab Bar (STAT / FOKUS / QUESTS / DATA / ITEMS)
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
                                                    onToggleLowEnergy = { viewModel.toggleLowEnergyMode() },
                                                    tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                                                )
                                                PipboyTab.FOCUS -> FocusScreen(
                                                    attributeXp = uiState.attributeXp,
                                                    perks = uiState.perks,
                                                    autoBreakEnabled = uiState.autoBreakEnabled,
                                                    isEnglish = uiState.isEnglish,
                                                    onAddXpAndCaps = { xp, caps -> viewModel.addXpAndCaps(xp, caps) },
                                                    onToggleAutoBreak = { viewModel.toggleAutoBreak() },
                                                    tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                                                )
                                                PipboyTab.QUESTS -> QuestsScreen(
                                                    quests = uiState.quests,
                                                    moodLogs = uiState.moodLogs,
                                                    journalEntries = uiState.journalEntries,
                                                    currentAp = uiState.currentAp,
                                                    lowEnergyMode = uiState.lowEnergyMode,
                                                    isEnglish = uiState.isEnglish,
                                                    onStartTimer = { viewModel.startQuestTimer(it) },
                                                    onStopTimer = { viewModel.stopQuestTimer(it) },
                                                    onPauseTimer = { viewModel.pauseQuestTimer(it) },
                                                    onPauseQuestForToday = { viewModel.pauseQuestForToday(it) },
                                                    onPauseAllRemainingQuestsForToday = { viewModel.pauseAllRemainingQuestsForToday() },
                                                    onTickTimers = { viewModel.tickQuestTimers() },
                                                    onCompleteQuestWithEffort = { quest, effort -> viewModel.completeQuestWithEffort(quest, effort) },
                                                    onUncompleteQuest = { viewModel.uncompleteQuest(it) },
                                                    onDeleteQuest = { viewModel.deleteQuest(it) },
                                                    onToggleEssential = { viewModel.toggleQuestEssential(it) },
                                                    onToggleMicroStepCompleted = { quest, step -> viewModel.toggleMicroStepCompleted(quest, step) },
                                                    onAddQuest = { viewModel.addQuest(it) },
                                                    onRollRandomQuest = { category -> viewModel.rollRandomQuest(category) },
                                                    selectedHeatmapDate = uiState.selectedHeatmapDate,
                                                    onSelectHeatmapDate = { viewModel.selectHeatmapDate(it) },
                                                    tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                                                )
                                                PipboyTab.DATA -> if (uiState.logLockEnabled && !dataTabUnlocked) {
                                                    DataTabLockScreen(
                                                        strings = strings,
                                                        error = dataLockError,
                                                        onUnlock = {
                                                            dataLockError = null
                                                            biometricPrompt.authenticate(promptInfo)
                                                        }
                                                    )
                                                } else {
                                                    DataScreen(
                                                        moodLogs = uiState.moodLogs,
                                                        journalEntries = uiState.journalEntries,
                                                        isEnglish = uiState.isEnglish,
                                                        onAddMoodLog = { viewModel.addMoodLog(it) },
                                                        onAddJournalEntry = { viewModel.addJournalEntry(it) },
                                                        tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                                                    )
                                                }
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
                                                    onTickRewardTimers = { viewModel.tickRewardTimers() },
                                                    onHealHp = { viewModel.healHp(it) },
                                                    tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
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
                                if (uiState.isLoggedIn && !uiState.showTutorial && uiState.isDailyCheckinNeeded) {
                                    DailyLpCheckinDialog(
                                        isEnglish = uiState.isEnglish,
                                        onConfirmLp = { startingLp -> viewModel.confirmDailyLpCheckin(startingLp) },
                                        onDismiss = { viewModel.dismissDailyLpCheckin() }
                                    )
                                }

                                // Fallout Terminal Hacking Minigame Overlay when Siren Alarm is Active!
                                if (uiState.isAlarmActive) {
                                    TerminalHackingDialog(
                                        isEnglish = uiState.isEnglish,
                                        isTestMode = uiState.isAlarmTestMode,
                                        availableCaps = uiState.caps,
                                        onSpendCaps = { cost -> viewModel.spendCaps(cost) },
                                        onSolveMinigame = { viewModel.solveAlarmHack() },
                                        onClose = { viewModel.stopAlarm() }
                                    )
                                }

                                if (uiState.showWhatsNew) {
                                    Dialog(onDismissRequest = { viewModel.dismissWhatsNew() }) {
                                        val colors = LocalPipboyColors.current
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(colors.surface)
                                                .border(2.dp, colors.primary)
                                                .padding(18.dp),
                                        ) {
                                            Column(
                                                verticalArrangement = Arrangement.spacedBy(14.dp)
                                            ) {
                                                DialogHeader(
                                                    title = strings.whatsNewTitle,
                                                    onClose = { viewModel.dismissWhatsNew() },
                                                    isEnglish = uiState.isEnglish
                                                )
                                                Text(
                                                    text = strings.whatsNewBody,
                                                    style = com.example.pipboyenergy.ui.theme.PipboyTypography.bodyMedium,
                                                    color = colors.primary,
                                                    textAlign = TextAlign.Start
                                                )
                                                PipboyButton(
                                                    text = strings.whatsNewDismiss,
                                                    onClick = { viewModel.dismissWhatsNew() },
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                            }
                                        }

                                    }
                                }

                                if (uiState.rewardNotificationMessage != null) {
                                    Dialog(onDismissRequest = { viewModel.dismissRewardNotification() }) {
                                        val colors = LocalPipboyColors.current
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(colors.surface)
                                                .border(2.dp, colors.primary)
                                                .padding(18.dp)
                                        ) {
                                            Column(
                                                verticalArrangement = Arrangement.spacedBy(14.dp)
                                            ) {
                                                DialogHeader(
                                                    title = strings.rewardReceivedTitle,
                                                    onClose = { viewModel.dismissRewardNotification() },
                                                    isEnglish = uiState.isEnglish
                                                )
                                                Text(
                                                    text = uiState.rewardNotificationMessage!!,
                                                    style = com.example.pipboyenergy.ui.theme.PipboyTypography.bodyMedium,
                                                    color = colors.primary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                PipboyButton(
                                                    text = strings.claimRewardButton,
                                                    onClick = { viewModel.dismissRewardNotification() },
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                            }
                                        }
                                    }
                                }

                            }

                        }
                    }

                    BackHandler(enabled = showSettings) {
                        showSettings = false
                    }

                    if (showSettings && !isLoading) {
                        val colors = LocalPipboyColors.current
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(colors.background)
                                .zIndex(40f)
                        ) {
                            SettingsScreen(
                                currentThemeStyle = uiState.themeStyle,
                                currentAppFont = uiState.appFont,
                                currentAppFontScale = uiState.appFontScale,
                                isEnglish = uiState.isEnglish,
                                selectedCountry = uiState.selectedCountry,
                                customR = uiState.customR,
                                customG = uiState.customG,
                                customB = uiState.customB,
                                userName = uiState.userName,
                                vaultNumber = uiState.vaultNumber,
                                logLockEnabled = uiState.logLockEnabled,
                                onToggleLanguage = { viewModel.toggleLanguage() },
                                onToggleLogLock = { viewModel.toggleLogLock() },
                                onUpdateCountry = { viewModel.updateCountry(it) },
                                onSaveRgbTheme = { r, g, b -> viewModel.saveRgbThemeOnly(r, g, b) },
                                onUpdateProfile = { name, vault -> viewModel.updateProfile(name, vault) },
                                onExportBackup = { viewModel.exportBackupJson() },
                                onImportBackup = { viewModel.importBackupJson(it) },
                                onLogout = { viewModel.logout() },
                                onClearData = { viewModel.clearAllData() },
                                onClose = { showSettings = false },
                                onTestMinigame = {
                                    showSettings = false
                                    viewModel.triggerAlarmTest()
                                },
                                onStartTutorial = {
                                    showSettings = false
                                    viewModel.startTutorial()
                                },
                                onSelectAppFont = { viewModel.setAppFont(it) },
                                onSelectAppFontScale = { viewModel.setAppFontScale(it) },
                                onReopenDailyCheckin = { viewModel.triggerDailyCheckin() },
                                tutorialStep = uiState.tutorialStep.takeIf { uiState.showTutorial }
                            )
                        }
                    }

                    if (
                        !isLoading &&
                        uiState.showTutorial &&
                        uiState.isLoggedIn &&
                        !uiState.isDailyCheckinNeeded &&
                        !uiState.showWhatsNew &&
                        !uiState.isAlarmActive
                    ) {
                        TutorialOverlay(
                            modifier = Modifier
                                .fillMaxSize()
                                .zIndex(50f),
                            step = uiState.tutorialStep,
                            strings = strings,
                            onPrevious = { viewModel.previousTutorialStep() },
                            onNext = { viewModel.nextTutorialStep() },
                            onSkip = { viewModel.completeOrSkipTutorial() }
                        )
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
