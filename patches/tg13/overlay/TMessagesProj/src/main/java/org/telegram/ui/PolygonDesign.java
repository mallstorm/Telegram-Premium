package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;

/** Screen-scoped Polygon tokens. Never installs a global Telegram theme or changes Cloud. */
public final class PolygonDesign {
    static final int BASE = 0xff0e101c;
    static final int SURFACE = 0xff181a2d;
    static final int LINE = 0xff303453;
    static final int PRIMARY = 0xfff5f2ff;
    static final int SECONDARY = 0xffbab8d8;
    static final int ACCENT = 0xffab8cff;
    static final int PINNED = 0xff25234a;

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
        colors(LINE, Theme.key_divider, Theme.key_actionBarDefaultSubmenuSeparator);
        colors(0x33ac8dff, Theme.key_listSelector, Theme.key_actionBarDefaultSelector, Theme.key_actionBarTabSelector);
        colors(ACCENT, Theme.key_telegram_color, Theme.key_windowBackgroundWhiteBlueText, Theme.key_windowBackgroundWhiteBlueText2,
                Theme.key_windowBackgroundWhiteBlueIcon, Theme.key_windowBackgroundWhiteLinkText, Theme.key_actionBarTabLine,
                Theme.key_actionBarTabActiveText, Theme.key_chats_nameMessage, Theme.key_chats_nameMessage_threeLines,
                Theme.key_chats_sentCheck, Theme.key_chats_sentReadCheck, Theme.key_chat_messagePanelSend, Theme.key_chat_messagePanelCursor,
                Theme.key_glass_tabSelected);
        colors(PRIMARY, Theme.key_chats_actionIcon, Theme.key_chats_unreadCounterText, Theme.key_glass_tabSelectedText);
        colors(0xff643bd7, Theme.key_chats_actionBackground, Theme.key_chats_unreadCounter);
        colors(0xff414363, Theme.key_chats_unreadCounterMuted);
        colors(0xff7a50ec, Theme.key_chats_actionPressedBackground);
        colors(PINNED, Theme.key_chats_pinnedOverlay);
        colors(0xff202440, Theme.key_chat_inBubble, Theme.key_chat_inFileBackground);
        colors(0xff303454, Theme.key_chat_inBubbleSelected, Theme.key_chat_inFileBackgroundSelected);
        colors(0xff5937ae, Theme.key_chat_outBubble, Theme.key_chat_outFileBackground);
        colors(0xff6945c9, Theme.key_chat_outBubbleSelected, Theme.key_chat_outFileBackgroundSelected);
        colors(0xff6641be, Theme.key_chat_outBubbleGradient1);
        colors(0, Theme.key_chat_outBubbleGradient2, Theme.key_chat_outBubbleGradient3,
                Theme.key_chat_inBubbleShadow, Theme.key_chat_outBubbleShadow);
        colors(0xff232542, Theme.key_chat_serviceBackground);
        colors(0xff2e3153, Theme.key_chat_serviceBackgroundSelected);
        colors(0xff61dca4, Theme.key_chats_secretName, Theme.key_chats_secretIcon, Theme.key_chats_onlineCircle);
    }

    private PolygonDesign() {}

    private static void colors(int value, int... keys) {
        for (int key : keys) COLORS.put(key, value);
    }

    static int color(int key) {
        int position = COLORS.indexOfKey(key);
        return position < 0 ? Theme.getColor(key) : COLORS.valueAt(position);
    }

    static final Theme.ResourcesProvider PROVIDER = new Theme.ResourcesProvider() {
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

    static GradientDrawable chatWallpaper() {
        return new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xff11132b, 0xff1d1940, 0xff0d1226});
    }

    interface CategoryListener { void selected(int category); }

    static LinearLayout categoryStrip(Context context, int selected, CategoryListener listener) {
        int[] icons = {R.drawable.msg_message, R.drawable.msg_contact, R.drawable.msg_groups, R.drawable.msg_channel};
        int[] labels = {R.string.FilterAllChats, R.string.PolygonCategoryPeople, R.string.FilterGroups, R.string.FilterChannels};
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(9), dp(1), dp(9), dp(1));
        for (int i = 0; i < labels.length; i++) {
            final int category = i;
            LinearLayout button = new LinearLayout(context);
            button.setOrientation(LinearLayout.VERTICAL);
            button.setGravity(Gravity.CENTER);
            button.setFocusable(true);
            button.setContentDescription(LocaleController.getString(labels[i]));
            ImageView image = new ImageView(context);
            image.setImportantForAccessibility(android.view.View.IMPORTANT_FOR_ACCESSIBILITY_NO);
            image.setImageResource(icons[i]);
            button.addView(image, new LinearLayout.LayoutParams(dp(15), dp(15)));
            TextView label = new TextView(context);
            label.setImportantForAccessibility(android.view.View.IMPORTANT_FOR_ACCESSIBILITY_NO);
            label.setText(LocaleController.getString(labels[i]));
            label.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            label.setTextSize(11);
            label.setGravity(Gravity.CENTER);
            label.setMaxLines(1);
            label.setEllipsize(TextUtils.TruncateAt.END);
            label.setIncludeFontPadding(false);
            LinearLayout.LayoutParams labelSize = new LinearLayout.LayoutParams(-1, -2);
            labelSize.topMargin = dp(2);
            button.addView(label, labelSize);
            LinearLayout.LayoutParams cell = new LinearLayout.LayoutParams(0, -1, 1f);
            cell.setMarginStart(dp(3));
            cell.setMarginEnd(dp(3));
            row.addView(button, cell);
            button.setOnClickListener(v -> {
                updateCategory(row, category);
                listener.selected(category);
            });
        }
        updateCategory(row, selected);
        return row;
    }

    static void updateCategory(LinearLayout row, int selected) {
        for (int i = 0; i < row.getChildCount(); i++) {
            LinearLayout button = (LinearLayout) row.getChildAt(i);
            boolean active = i == selected;
            button.setSelected(active);
            ((ImageView) button.getChildAt(0)).setColorFilter(active ? PRIMARY : SECONDARY);
            ((TextView) button.getChildAt(1)).setTextColor(active ? PRIMARY : SECONDARY);
            GradientDrawable fill;
            if (active) {
                fill = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{0xff674fc0, 0xff4821a8});
                fill.setCornerRadius(dp(13));
                fill.setStroke(dp(1), 0xff8e75dd);
            } else {
                fill = panel(SURFACE, 13, LINE);
            }
            button.setBackground(new RippleDrawable(ColorStateList.valueOf(0x36ffffff), fill, null));
        }
    }
}
