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
        tile.label = getString(com.example.pipboyenergy.R.string.quick_tile_title)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val hpLabel = getString(com.example.pipboyenergy.R.string.quick_tile_hp_format, lp)
            val modeLabel = getString(
                if (repository.lowEnergyMode) {
                    com.example.pipboyenergy.R.string.quick_tile_status_low_energy
                } else {
                    com.example.pipboyenergy.R.string.quick_tile_status_ready
                }
            )
            tile.subtitle = "$hpLabel · $modeLabel"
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
