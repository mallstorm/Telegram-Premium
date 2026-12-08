package org.telegram.messenger.telepremium;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/** Small UI switches of TelePremium that other screens read. */
public final class TelePremiumUiPrefs {
    private TelePremiumUiPrefs() {}

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences("telepremium_ui", Context.MODE_PRIVATE);
    }

    /** Preserve Classic/Modern users' existing choice until they explicitly pick a mode. */
    public static TelePremiumDesign design() {
        SharedPreferences current = prefs();
        return TelePremiumDesign.resolve(current.getString("shell_design", null),
                current.getBoolean("classic_ui_11x_enabled", true));
    }

    public static boolean classicUiEnabled() {
        return design() == TelePremiumDesign.CLASSIC;
    }

    public static boolean setDesign(TelePremiumDesign design) {
        return prefs().edit()
                .putString("shell_design", design.key)
                .putBoolean("classic_ui_11x_enabled", design == TelePremiumDesign.CLASSIC)
                .commit();
    }

    public static void setClassicUiEnabled(boolean enabled) {
        setDesign(enabled ? TelePremiumDesign.CLASSIC : TelePremiumDesign.MODERN);
    }

    /** Telegram Premium / Stars / Business / Gift rows in Settings (off: they duplicated TelePremium). */
    public static boolean showTelegramPremiumBlock() { return prefs().getBoolean("show_tg_premium", false); }

    public static void setShowTelegramPremiumBlock(boolean value) { prefs().edit().putBoolean("show_tg_premium", value).apply(); }

    /** TelePremium player card in the notification shade instead of the system media style. */
    public static boolean customPlayerNotification() { return prefs().getBoolean("custom_player_notification", true); }

    public static void setCustomPlayerNotification(boolean value) { prefs().edit().putBoolean("custom_player_notification", value).apply(); }
}
