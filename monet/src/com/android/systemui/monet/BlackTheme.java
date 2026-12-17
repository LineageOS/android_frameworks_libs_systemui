/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.systemui.monet;

import android.annotation.Nullable;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;

import java.util.Map;

/**
 * Night-only dark values of the colors darkened by the pure black dark mode.
 */
public final class BlackTheme {
    /** Resource configuration the pure black dark values are qualified with. */
    public static final String NIGHT_CONFIGURATION = "night";

    private static final Map<String, Integer> TONES = Map.ofEntries(
            Map.entry("background", 0),
            Map.entry("surface", 0),
            Map.entry("surface_dim", 0),
            Map.entry("surface_container_lowest", 0),
            Map.entry("surface_container_low", 0),
            Map.entry("surface_container", 0),
            Map.entry("surface_container_high", 9),
            Map.entry("surface_container_highest", 12),
            Map.entry("surface_variant", 12),
            Map.entry("surface_bright", 9),
            Map.entry("neutral1_500", 14),
            Map.entry("neutral1_600", 12),
            Map.entry("neutral1_700", 10),
            Map.entry("neutral1_800", 9),
            Map.entry("neutral1_900", 0),
            Map.entry("neutral1_1000", 0),
            Map.entry("neutral2_500", 14),
            Map.entry("neutral2_600", 12),
            Map.entry("neutral2_700", 10),
            Map.entry("neutral2_800", 9),
            Map.entry("neutral2_900", 0),
            Map.entry("neutral2_1000", 0));

    private BlackTheme() {
    }

    /**
     * Returns the pure black dark value of a color, or {@code null} if it keeps its dark value.
     *
     * @param name       The color name, as keyed in {@link DynamicColors}.
     * @param color      The dynamic color resolving that name.
     * @param darkScheme The dark color scheme the regular dark value comes from.
     */
    @Nullable
    public static Integer getNightDarkColor(String name, DynamicColor color,
            ColorScheme darkScheme) {
        Integer tone = TONES.get(name);
        if (tone == null) {
            return null;
        }
        return color.palette.apply(darkScheme.getMaterialScheme()).tone(tone);
    }
}
