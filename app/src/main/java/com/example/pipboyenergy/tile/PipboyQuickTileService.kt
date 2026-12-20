package com.example.pipboyenergy.tile

import android.content.Intent
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.example.pipboyenergy.MainActivity
import com.example.pipboyenergy.data.repository.PipboyRepository

class PipboyQuickTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        val repository = PipboyRepository(this)
        val lp = repository.currentHp
        val tile = qsTile ?: return
        tile.state = Tile.STATE_ACTIVE
        tile.label = "Pip-Boy LP: $lp"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.subtitle = if (repository.lowEnergyMode) "Low-Energy ON" else "Vault Ready"
        }
        tile.updateTile()
    }

    @Suppress("DEPRECATION")
    override fun onClick() {
        super.onClick()
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        startActivityAndCollapse(intent)
    }
}
