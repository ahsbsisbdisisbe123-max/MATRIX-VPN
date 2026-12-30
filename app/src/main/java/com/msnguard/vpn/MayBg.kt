package com.msnguard.vpn

import android.content.Context
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable

/** MATRIX VPN page background: the palette canvas with soft blue / violet / teal glows. */
object MayBg {
    fun make(ctx: Context, p: AppAppearance.Palette): Drawable {
        val d = ctx.resources.displayMetrics.density
        fun glow(cx: Float, cy: Float, radiusDp: Float, color: Int): Drawable = GradientDrawable().apply {
            gradientType = GradientDrawable.RADIAL_GRADIENT
            setGradientCenter(cx, cy)
            gradientRadius = radiusDp * d
            colors = intArrayOf(color, Sculpt.withAlpha(color, 0f))
        }
        return LayerDrawable(
            arrayOf(
                ColorDrawable(p.canvas),
                glow(0.12f, 0.20f, 360f, Sculpt.withAlpha(p.primary, 0.30f)),
                glow(0.92f, 0.55f, 340f, Sculpt.withAlpha(p.neonViolet, 0.22f)),
                glow(0.40f, 1.00f, 380f, Sculpt.withAlpha(p.mint, 0.16f)),
            ),
        )
    }
}
