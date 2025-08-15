package com.machete.circle3d.Utily;

import android.content.Context;

public class PrefUtils {
    public static void putBoolean(String str, boolean z, Context context) {
        context.getSharedPreferences("config", 0).edit().putBoolean(str, z).commit();
    }

    public static boolean getBoolean(String str, boolean z, Context context) {
        return context.getSharedPreferences("config", 0).getBoolean(str, z);
    }

    public static void putString(String str, String str2, Context context) {
        context.getSharedPreferences("config", 0).edit().putString(str, str2).commit();
    }

    public static String getString(String str, String str2, Context context) {
        return context.getSharedPreferences("config", 0).getString(str, str2);
    }

    public static void putInt(String str, int i, Context context) {
        context.getSharedPreferences("config", 0).edit().putInt(str, i).commit();
    }

    public static int getInt(String str, int i, Context context) {
        return context.getSharedPreferences("config", 0).getInt(str, i);
    }

    public static void remove(String str, Context context) {
        context.getSharedPreferences("config", 0).edit().remove(str).commit();
    }
}
