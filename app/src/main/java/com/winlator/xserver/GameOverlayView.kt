package com.winlator.xserver

import android.content.Context
import android.view.MotionEvent
import androidx.compose.ui.platform.ComposeView

class GameOverlayView(ctx: Context) : ComposeView(ctx) {
    init {
        setContent {
            // layout simple: stick izquierdo, 4 botones
            GamepadHUD(
                onLeftStick = { x, y -> XInputBridge.sendAxis(0, x, y) },
                onButtonA = { XInputBridge.sendButton(0, true) }
            )
        }
        // ventana inmersiva, sin barra
        systemUiVisibility = SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                             SYSTEM_UI_FLAG_FULLSCREEN
    }
    override fun onTouchEvent(e: MotionEvent): Boolean {
        // no pasa al escritorio, solo al puente
        return true
    }
}
