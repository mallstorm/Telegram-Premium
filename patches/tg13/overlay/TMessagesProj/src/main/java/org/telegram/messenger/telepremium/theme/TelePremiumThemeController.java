package org.telegram.messenger.telepremium.theme;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.telepremium.TelePremiumShell;
import org.telegram.ui.ActionBar.Theme;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public final class TelePremiumThemeController {
    private TelePremiumThemeController() {}

    public static TelePremiumThemePreset getCurrent(Context context) {
        return TelePremiumThemeRegistry.get(TelePremiumThemeIconRegistry.getCurrentThemeId(context));
    }

    public static TelePremiumThemePreset getPresentation(Context context) {
        return TelePremiumShell.isPolygon() ? TelePremiumThemeResources.POLYGON : getCurrent(context);
    }

    public static void applySavedTheme(Context context, boolean recreate) {
        if (!TelePremiumThemeStore.hasTheme(context)) return;
        applyTheme(context, TelePremiumThemeStore.getThemeId(context, TelePremiumThemeRegistry.DEFAULT_THEME), recreate);
    }

    /**
     * TelePremium presets are the only themes of the app: if none was ever chosen the default preset is
     * applied, and if Telegram switched to one of its own themes the saved preset is restored.
     */
    public static void ensureShellTheme(Context context) {
        if (context == null) return;
        String id = TelePremiumThemeStore.getThemeId(context, TelePremiumThemeRegistry.DEFAULT_THEME);
        Theme.ThemeInfo active = Theme.getActiveTheme();
        String key = active == null ? null : active.getKey();
        if (key == null || !key.equals(activeThemeName(id))) {
            applyTheme(context, id, false);
        } else {
            applySystemBars(context, TelePremiumThemeRegistry.get(id));
            TelePremiumChatWallpapers.afterThemeApplied(null);
        }
    }

    private static final String THEME_KEY_PREFIX = "TelePremium_";
    private static final String POLYGON_THEME_KEY = THEME_KEY_PREFIX + "Polygon_v2_";

    private static String activeThemeName(String presetId) {
        return (TelePremiumShell.isPolygon() ? POLYGON_THEME_KEY : THEME_KEY_PREFIX) + presetId + ".attheme";
    }

    private static boolean guardInstalled;
    private static boolean guardBusy;

    private static final NotificationCenter.NotificationCenterDelegate GUARD = (id, account, args) -> {
        if (id != NotificationCenter.didSetNewTheme || guardBusy) return;
        Theme.ThemeInfo active = Theme.getActiveTheme();
        String key = active == null ? null : active.getKey();
        String savedId = TelePremiumThemeStore.getThemeId(ApplicationLoader.applicationContext, TelePremiumThemeRegistry.DEFAULT_THEME);
        if (key != null && key.equals(activeThemeName(savedId))) return;
        guardBusy = true;
        AndroidUtilities.runOnUIThread(() -> {
            try {
                ensureShellTheme(ApplicationLoader.applicationContext);
            } finally {
                guardBusy = false;
            }
        }, 60);
    };

    /**
     * There is no day/night mode: whatever switches Telegram to a built-in theme (the stock chat-list
     * menu item, theme settings, system dark mode) is reverted to the saved TelePremium preset.
     */
    public static void installGuard() {
        if (guardInstalled) return;
        guardInstalled = true;
        TelePremiumChatWallpapers.install();
        NotificationCenter.getGlobalInstance().addObserver(GUARD, NotificationCenter.didSetNewTheme);
    }

    public static boolean reapplyCurrent(Context context, boolean recreate) {
        return applyTheme(context, TelePremiumThemeStore.getThemeId(context, TelePremiumThemeRegistry.DEFAULT_THEME), recreate);
    }

    public static boolean applyTheme(Context context, String themeId, boolean recreate) {
        TelePremiumThemePreset preset = TelePremiumThemeRegistry.get(themeId);
        try {
            File dir = new File(ApplicationLoader.getFilesDirFixed(), "telepremium/themes");
            if (!dir.exists() && !dir.mkdirs()) return false;
            String themeName = activeThemeName(preset.id);
            boolean polygon = TelePremiumShell.isPolygon();
            File file = new File(dir, (polygon ? "polygon-v2-" : "") + preset.id + ".attheme");
            byte[] data = TelePremiumThemeResources.buildAttheme(context, preset, polygon).getBytes(StandardCharsets.UTF_8);
            try (FileOutputStream out = new FileOutputStream(file, false)) {
                out.write(data);
            }
            // A TelePremium theme is an explicit choice: stop Telegram's automatic day/night switching.
            // With "follow system" on (the Android 10+ default) Telegram replaces any dark *day* theme
            // by its default light one, which is why the dark preset never stuck.
            disableAutoNight();
            Theme.ThemeInfo before = Theme.getActiveTheme();
            Theme.OverrideWallpaperInfo carry = before == null ? null : before.overrideWallpaper;
            Theme.ThemeInfo applied = Theme.applyThemeFile(file, themeName, null, false);
            if (applied == null) return false;
            // Day and night are the same theme: any stock day/night switch lands on this preset again.
            try { Theme.setCurrentNightTheme(applied); } catch (Throwable ignore) {}
            TelePremiumThemeStore.setThemeId(context, preset.id);
            // chat wallpapers are independent of the preset and of the shell
            TelePremiumChatWallpapers.afterThemeApplied(carry);
            applySystemBars(context, preset);
            if (recreate && context instanceof Activity) {
                Activity activity = (Activity) context;
                activity.getWindow().getDecorView().post(activity::recreate);
            }
            return true;
        } catch (Throwable ignore) {
            return false;
        }
    }

    private static void disableAutoNight() {
        try {
            if (Theme.selectedAutoNightType != Theme.AUTO_NIGHT_TYPE_NONE) {
                Theme.selectedAutoNightType = Theme.AUTO_NIGHT_TYPE_NONE;
                Theme.cancelAutoNightThemeCallbacks();
                Theme.saveAutoNightThemeConfig();
            }
        } catch (Throwable ignore) {
        }
    }

    /**
     * System bars belong to Telegram: it derives status/navigation icon colors from the visible
     * fragment and the active theme (edge-to-edge in 13.x). Writing window colors/flags here fought
     * that logic and left mismatched bars on light/dark presets, so only ask Telegram to re-check.
     */
    public static void applySystemBars(Context context, TelePremiumThemePreset preset) {
        AndroidUtilities.runOnUIThread(() -> NotificationCenter.getGlobalInstance()
                .postNotificationName(NotificationCenter.needCheckSystemBarColors, true));
    }

    public static void showQuickThemeSelector(Context context, View anchor, Runnable onApplied) {
        final TelePremiumThemePreset current = getCurrent(context);
        final boolean polygon = TelePremiumShell.isPolygon();
        final int background = polygon ? Theme.getColor(Theme.key_dialogBackground) : current.surfaceElevated;
        final int text = polygon ? Theme.getColor(Theme.key_dialogTextBlack) : current.textPrimary;
        final int accent = polygon ? Theme.getColor(Theme.key_dialogButton) : current.accent;
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(AndroidUtilities.dp(12), AndroidUtilities.dp(10), AndroidUtilities.dp(12), AndroidUtilities.dp(10));
        root.setBackgroundColor(background);

        TextView title = new TextView(context);
        title.setText("Оформление · " + current.displayName);
        title.setTextSize(15);
        title.setTextColor(text);
        title.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        title.setPadding(AndroidUtilities.dp(6), 0, 0, AndroidUtilities.dp(8));
        root.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        PopupWindow popup = new PopupWindow(root, AndroidUtilities.dp(340), ViewGroup.LayoutParams.WRAP_CONTENT, true);
        popup.setOutsideTouchable(true);
        popup.setBackgroundDrawable(new ColorDrawable(background));
        if (Build.VERSION.SDK_INT >= 21) popup.setElevation(AndroidUtilities.dp(10));

        LinearLayout row = null;
        int index = 0;
        for (TelePremiumThemePreset preset : TelePremiumThemeRegistry.all()) {
            if (index % 5 == 0) {
                row = new LinearLayout(context);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER);
                root.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, AndroidUtilities.dp(76)));
            }
            LinearLayout item = new LinearLayout(context);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setContentDescription("Применить тему " + preset.displayName);

            ImageView icon = new ImageView(context);
            icon.setImageResource(preset.iconResource);
            icon.setColorFilter(preset.accent, PorterDuff.Mode.SRC_IN);
            item.addView(icon, new LinearLayout.LayoutParams(AndroidUtilities.dp(28), AndroidUtilities.dp(28)));

            TextView label = new TextView(context);
            label.setText(shortName(preset.displayName));
            label.setTextSize(9);
            label.setTextColor(text);
            label.setGravity(Gravity.CENTER);
            label.setMaxLines(1);
            item.addView(label, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, AndroidUtilities.dp(28)));

            item.setOnClickListener(v -> {
                popup.dismiss();
                if (applyTheme(context, preset.id, true) && onApplied != null) onApplied.run();
            });
            row.addView(item, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
            index++;
        }

        TextView all = new TextView(context);
        all.setText("Все темы ›");
        all.setTextColor(accent);
        all.setTextSize(14);
        all.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        all.setPadding(AndroidUtilities.dp(6), AndroidUtilities.dp(4), AndroidUtilities.dp(6), 0);
        root.addView(all, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, AndroidUtilities.dp(38)));
        all.setOnClickListener(v -> {
            popup.dismiss();
            if (context instanceof Activity) {
                try {
                    Class<?> cls = Class.forName("org.telegram.ui.TelePremiumAppearanceActivity");
                    Object fragment = cls.newInstance();
                    java.lang.reflect.Method m = context.getClass().getMethod("presentFragment", Class.forName("org.telegram.ui.ActionBar.BaseFragment"));
                    m.invoke(context, fragment);
                } catch (Throwable tpError) { org.telegram.messenger.FileLog.e(tpError); }
            }
        });

        int x = -AndroidUtilities.dp(300);
        popup.showAsDropDown(anchor, x, -anchor.getHeight());
    }

    private static String shortName(String name) {
        String[] parts = name.split(" ");
        return parts.length > 1 ? parts[0] : name;
    }
}
