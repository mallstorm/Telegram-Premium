package org.telegram.messenger.telepremium;

import android.app.Activity;

import org.telegram.messenger.R;
import org.telegram.messenger.telepremium.theme.TelePremiumThemeController;

/** Three renderers, one engine, account store, and user theme. */
public final class TelePremiumShell {
    private TelePremiumShell() {}

    public static TelePremiumDesign design() {
        return TelePremiumUiPrefs.design();
    }

    public static boolean isClassic() {
        return design() == TelePremiumDesign.CLASSIC;
    }

    public static boolean isPolygon() {
        return design() == TelePremiumDesign.POLYGON;
    }

    public static String shortName() {
        switch (design()) {
            case POLYGON:
                return TPStrings.get("TP_ShellPolygonShort", R.string.TP_ShellPolygonShort);
            case CLASSIC:
                return TPStrings.get("TP_ShellClassicShort", R.string.TP_ShellClassicShort);
            default:
                return TPStrings.get("TP_ShellModernShort", R.string.TP_ShellModernShort);
        }
    }

    public static boolean switchTo(Activity activity, TelePremiumDesign target) {
        if (activity == null || activity.isFinishing() || target == null || design() == target) return false;
        if (!TelePremiumUiPrefs.setDesign(target)) return false;
        try {
            TelePremiumThemeController.ensureShellTheme(activity);
        } catch (RuntimeException e) {
            org.telegram.messenger.FileLog.e(e);
        }
        activity.getWindow().getDecorView().post(activity::recreate);
        return true;
    }
}
