package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import org.telegram.messenger.telepremium.TPStrings;
import org.telegram.messenger.telepremium.TelePremiumShell;
import org.telegram.ui.ActionBar.BaseFragment;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;

/** Screen-scoped Polygon tokens. Never installs a global theme. Cloud uses the same tokens only in its view layer. */
public final class PolygonDesign {
    static final int BASE = 0xff10151b;
    static final int SURFACE = 0xff1b242e;
    static final int LINE = 0xff3c4c5b;
    static final int PRIMARY = 0xfff2f5fa;
    static final int SECONDARY = 0xffbac6d2;
    static final int ACCENT = 0xff9fe2d0;
    static final int PINNED = 0xff243441;
    static final int BUTTON = 0xff2b665d;
    static final int BUTTON_PRESSED = 0xff34746b;
    static final int BADGE = 0xff38675e;

    public static final String BRAND = "Polygon Core";
    public static final int MEDIA_BASE = BASE, MEDIA_SURFACE = SURFACE, MEDIA_LINE = LINE,
            MEDIA_ACCENT = ACCENT, MEDIA_PRIMARY = PRIMARY, MEDIA_SECONDARY = SECONDARY;
    public static final int STORY_CONTROL = 0xb3212d36;
    public static final int STORY_TOUCH = 0x55ffffff;

    /** No app-wide Theme mutation. Explicit per-chat providers and Cloud-owned pages stay untouched. */
    public static void installFor(BaseFragment fragment) {
        if (!TelePremiumShell.isPolygon() || fragment.getResourceProvider() != null) return;
        if (fragment instanceof DialogsActivity || fragment instanceof MainTabsActivity
                || fragment instanceof SettingsActivity || fragment instanceof ContactsActivity
                || fragment instanceof CallLogActivity || fragment instanceof TopicsFragment
                || fragment instanceof ProfileActivity || fragment instanceof GroupCreateActivity
                || fragment instanceof ChatUsersActivity || fragment instanceof ChatEditActivity
                || fragment instanceof UserInfoActivity || fragment instanceof PrivacySettingsActivity
                || fragment instanceof NotificationsSettingsActivity || fragment instanceof DataSettingsActivity
                || fragment instanceof FiltersSetupActivity || fragment instanceof SessionsActivity
                || fragment instanceof LanguageSelectActivity || fragment instanceof TelePremiumInterfaceModeActivity
                || fragment instanceof TelePremiumCenterActivity || fragment instanceof TelePremiumAppearanceActivity
                || fragment instanceof TelePremiumAccountCenterActivity || fragment instanceof TelePremiumDownloadsActivity
                || fragment instanceof TelePremiumNetworkCenterActivity || fragment instanceof TelePremiumNetworkProfileActivity
                || fragment instanceof TelePremiumAiActivity || fragment instanceof TelePremiumAnalyzerActivity
                || fragment instanceof TelePremiumOverviewActivity || fragment instanceof TelePremiumFolderLockSettingsActivity
                || fragment instanceof TelePremiumFolderLockActivity || fragment instanceof TelePremiumChatWallpapersActivity
                || fragment instanceof TelePremiumSessionBackupActivity || fragment instanceof TelePremiumGhostActivity
                || fragment instanceof TelePremiumXrayProfilesActivity || fragment instanceof ThemeActivity
                || fragment instanceof TelePremiumCloudActivity || fragment instanceof TelePremiumCloudSpecialActivity
                || fragment instanceof TelePremiumCloudSecurityActivity || fragment instanceof TelePremiumCloudFolderPickerActivity
                || fragment instanceof TelePremiumCloudUnlockActivity || fragment instanceof TelePremiumCloudDiagnosticsActivity
                || fragment instanceof TelePremiumFileCenterActivity || fragment instanceof TelePremiumServiceActivity
                || fragment instanceof CacheControlActivity || fragment instanceof ProxySettingsActivity
                || fragment instanceof LiteModeSettingsActivity || fragment instanceof NotificationsCustomSettingsActivity
                || fragment instanceof InviteContactsActivity || fragment instanceof ContactAddActivity) {
            fragment.setResourceProvider(PROVIDER);
        }
    }

    static String centerTitle() {
        return TPStrings.isRussian() ? "Центр Polygon" : "Polygon Center";
    }

    static android.graphics.drawable.Drawable row(int background, int radius) {
        return new android.graphics.drawable.RippleDrawable(
                android.content.res.ColorStateList.valueOf(0x309fe2d0), panel(background, radius, LINE), null);
    }

    static String categoryLabel(int category) {
        switch (category) {
            case 1: return TPStrings.get("TP_PolygonPeople", R.string.TP_PolygonPeople);
            case 2: return LocaleController.getString(R.string.FilterGroups);
            case 3: return LocaleController.getString(R.string.FilterChannels);
            default: return LocaleController.getString(R.string.FilterAllChats);
        }
    }

    private static final SparseIntArray COLORS = new SparseIntArray();
    static {
        colors(BASE, Theme.key_windowBackgroundWhite);
        colors(SURFACE, Theme.key_windowBackgroundGray, Theme.key_actionBarDefault, Theme.key_actionBarDefaultSubmenuBackground,
                Theme.key_dialogBackground, Theme.key_chat_messagePanelBackground);
        colors(PRIMARY, Theme.key_windowBackgroundWhiteBlackText, Theme.key_actionBarDefaultTitle, Theme.key_actionBarDefaultIcon,
                Theme.key_actionBarDefaultSearch, Theme.key_actionBarDefaultSubmenuItem, Theme.key_dialogTextBlack, Theme.key_chats_name,
                Theme.key_chats_nameArchived, Theme.key_chat_messageTextIn, Theme.key_chat_messageTextOut, Theme.key_chat_messagePanelText,
                Theme.key_chat_inFileNameText, Theme.key_chat_outFileNameText, Theme.key_chat_serviceText);
        colors(SECONDARY, Theme.key_actionBarDefaultSubtitle, Theme.key_actionBarDefaultSearchPlaceholder,
                Theme.key_actionBarDefaultSubmenuItemIcon, Theme.key_windowBackgroundWhiteGrayText, Theme.key_windowBackgroundWhiteGrayText2,
                Theme.key_windowBackgroundWhiteGrayText3, Theme.key_windowBackgroundWhiteHintText, Theme.key_windowBackgroundWhiteGrayIcon,
                Theme.key_chats_message, Theme.key_chats_message_threeLines, Theme.key_chats_messageArchived, Theme.key_chats_date,
                Theme.key_chats_muteIcon, Theme.key_chats_pinnedIcon, Theme.key_chat_inTimeText, Theme.key_chat_outTimeText,
                Theme.key_chat_inTimeSelectedText, Theme.key_chat_outTimeSelectedText, Theme.key_chat_messagePanelIcons, Theme.key_chat_messagePanelHint,
                Theme.key_chat_inFileInfoText, Theme.key_chat_outFileInfoText, Theme.key_glass_tabUnselected, Theme.key_dialogTextGray2);
        colors(LINE, Theme.key_radioBackground, Theme.key_divider, Theme.key_actionBarDefaultSubmenuSeparator);
        colors(0x339fe2d0, Theme.key_listSelector, Theme.key_actionBarDefaultSelector, Theme.key_actionBarTabSelector);
        colors(ACCENT, Theme.key_windowBackgroundWhiteBlueHeader, Theme.key_windowBackgroundWhiteBlueText3, Theme.key_telegram_color, Theme.key_windowBackgroundWhiteBlueText, Theme.key_windowBackgroundWhiteBlueText2,
                Theme.key_windowBackgroundWhiteBlueIcon, Theme.key_windowBackgroundWhiteLinkText, Theme.key_actionBarTabLine,
                Theme.key_actionBarTabActiveText, Theme.key_chats_nameMessage, Theme.key_chats_nameMessage_threeLines,
                Theme.key_chats_sentCheck, Theme.key_chats_sentReadCheck, Theme.key_chat_messagePanelSend, Theme.key_chat_messagePanelCursor,
                Theme.key_glass_tabSelected);
        colors(PRIMARY, Theme.key_chats_actionIcon, Theme.key_chats_unreadCounterText, Theme.key_glass_tabSelectedText);
        colors(BUTTON, Theme.key_chats_actionBackground, Theme.key_featuredStickers_addButton);
        colors(BUTTON_PRESSED, Theme.key_featuredStickers_addButtonPressed, Theme.key_chats_actionPressedBackground);
        colors(BADGE, Theme.key_chats_unreadCounter, Theme.key_chats_tabUnreadActiveBackground,
                Theme.key_chats_tabUnreadUnactiveBackground);
        colors(PRIMARY, Theme.key_featuredStickers_buttonText, Theme.key_featuredStickers_buttonProgress);
        colors(SECONDARY, Theme.key_glass_defaultText, Theme.key_glass_defaultIcon);
        colors(0xff3c4d60, Theme.key_chats_unreadCounterMuted);
        colors(PINNED, Theme.key_chats_pinnedOverlay);
        colors(0xff222c37, Theme.key_chat_inBubble, Theme.key_chat_inFileBackground);
        colors(0xff344657, Theme.key_chat_inBubbleSelected, Theme.key_chat_inFileBackgroundSelected);
        colors(0xff1f4d48, Theme.key_chat_outBubble, Theme.key_chat_outFileBackground);
        colors(0xff24554f, Theme.key_chat_outBubbleSelected, Theme.key_chat_outFileBackgroundSelected);
        colors(0xff20534d, Theme.key_chat_outBubbleGradient1);
        colors(0, Theme.key_chat_outBubbleGradient2, Theme.key_chat_outBubbleGradient3,
                Theme.key_chat_inBubbleShadow, Theme.key_chat_outBubbleShadow);
        colors(0xff23313c, Theme.key_chat_serviceBackground);
        colors(0xff344352, Theme.key_chat_serviceBackgroundSelected);
        colors(0xff61dca4, Theme.key_chats_secretName, Theme.key_chats_secretIcon, Theme.key_chats_onlineCircle);
        colors(SURFACE, Theme.key_dialogBackgroundGray, Theme.key_glass_targetMainTabs, Theme.key_glass_targetMainTopPanel, Theme.key_actionBarActionModeDefault, Theme.key_actionBarDefaultArchived, Theme.key_chat_emojiPanelBackground, Theme.key_chats_archiveBackground, Theme.key_windowBackgroundWhiteInputField);
        colors(PRIMARY, Theme.key_telegram_color_dialogsLogo, Theme.key_actionBarDefaultArchivedTitle, Theme.key_actionBarDefaultArchivedIcon, Theme.key_actionBarDefaultArchivedSearch, Theme.key_actionBarActionModeDefaultIcon, Theme.key_profile_title, Theme.key_profile_actionIcon);
        colors(SECONDARY, Theme.key_windowBackgroundWhiteGrayText4, Theme.key_dialogTextGray3, Theme.key_emptyListPlaceholder, Theme.key_actionBarDefaultArchivedSearchPlaceholder, Theme.key_profile_status, Theme.key_profile_tabText, Theme.key_chat_status);
        colors(ACCENT, Theme.key_profile_tabSelectedText, Theme.key_profile_tabSelectedLine, Theme.key_telegram_color_text, Theme.key_dialogTextLink, Theme.key_dialogButton, Theme.key_chat_inFileProgress, Theme.key_chat_outFileProgress, Theme.key_switchTrackChecked, Theme.key_radioBackgroundChecked);
        colors(LINE, Theme.key_chat_messagePanelShadow);
        colors(SURFACE, Theme.key_graySection, Theme.key_windowBackgroundUnchecked, Theme.key_windowBackgroundGrayShadow);
        colors(SECONDARY, Theme.key_graySectionText);
        colors(PINNED, Theme.key_windowBackgroundChecked);
        colors(0xffff9aa4, Theme.key_text_RedBold);
    }

    private PolygonDesign() {}

    public static GradientDrawable gloss(int top, int bottom, int radius) {
        GradientDrawable drawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{top, bottom});
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(1), LINE);
        return drawable;
    }

    private static void colors(int value, int... keys) {
        for (int key : keys) COLORS.put(key, value);
    }

    static int color(int key) {
        int position = COLORS.indexOfKey(key);
        return position < 0 ? Theme.getColor(key) : COLORS.valueAt(position);
    }

    public static final Theme.ResourcesProvider PROVIDER = new Theme.ResourcesProvider() {
        @Override public int getColor(int key) { return color(key); }
        @Override public boolean isDark() { return true; }
    };

    static GradientDrawable panel(int color, int radius, int stroke) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        if (stroke != 0) drawable.setStroke(dp(1), stroke);
        return drawable;
    }

    public static android.graphics.drawable.Drawable floatingButton(boolean secondary) {
        return new android.graphics.drawable.RippleDrawable(
                android.content.res.ColorStateList.valueOf(0x38ffffff),
                gloss(secondary ? 0xff2a3c49 : BUTTON_PRESSED, secondary ? SURFACE : BUTTON, 11), null);
    }

    static GradientDrawable chatWallpaper() {
        return new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xff101820, 0xff182530, 0xff10171f});
    }

}
