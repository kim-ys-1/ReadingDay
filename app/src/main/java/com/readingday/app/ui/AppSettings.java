package com.readingday.app.ui;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

public final class AppSettings {
    private AppSettings() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("settings", Context.MODE_PRIVATE);
    }

    public static float textScale(Context context) {
        return prefs(context).getFloat("textScale", 1f);
    }

    public static void setTextScale(Context context, float scale) {
        prefs(context).edit().putFloat("textScale", scale).apply();
    }

    public static int theme(Context context) {
        return prefs(context).getInt("theme", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }

    public static void setTheme(Context context, int mode) {
        prefs(context).edit().putInt("theme", mode).apply();
        AppCompatDelegate.setDefaultNightMode(mode);
    }
}
