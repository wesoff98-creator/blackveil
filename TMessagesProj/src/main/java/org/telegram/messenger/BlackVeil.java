package org.telegram.messenger;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;

/**
 * BlackVeil build flags.
 * Personal client. These switches are compiled in, not user-facing yet.
 */
public class BlackVeil {

    /** No read receipts, no typing indicator, never announce "online". */
    public static boolean ghostMode = true;

    /** Keep messages that the other side deletes. */
    public static boolean antiDelete = true;

    /** Do not request or render sponsored messages. */
    public static boolean noSponsored = true;

    /** Always run the black/red Night theme, whatever the system setting is. */
    public static boolean forceDark = true;

    /** Allow screenshots in secret chats and of self-destructing media. */
    public static boolean freeScreenshots = true;

    /** Do not tell the other side that a screenshot was taken. */
    public static boolean noScreenshotNotice = true;

    /** Keep self-destructing media after its timer runs out. */
    public static boolean keepExpiringMedia = true;

    /** Treat this client as Premium for client-side gated features (not server limits). */
    public static boolean premiumUnlock = true;

    /**
     * Requests that would tell Telegram (and therefore other people) that this client is
     * active, reading or typing. Dropped before they leave the device while ghostMode is on.
     */
    public static boolean shouldBlockGhostRequest(Object object) {
        if (!ghostMode || object == null) {
            return false;
        }
        if (object instanceof org.telegram.tgnet.tl.TL_account.updateStatus) {
            return !((org.telegram.tgnet.tl.TL_account.updateStatus) object).offline;
        }
        String name = object.getClass().getSimpleName();
        switch (name) {
            case "TL_messages_readHistory":
            case "TL_channels_readHistory":
            case "TL_messages_readMessageContents":
            case "TL_channels_readMessageContents":
            case "TL_messages_setTyping":
            case "TL_channels_setTyping":
                return true;
            default:
                return false;
        }
    }

    private static BitmapDrawable backgroundDrawable;

    /**
     * One cached, downscaled background for the whole app. Decoding per LaunchActivity
     * creation leaked a full-size bitmap on every recreate and eventually crashed the app.
     */
    private static Bitmap logoBitmap;

    public static synchronized Bitmap getLogo(Context context) {
        if (logoBitmap == null) {
            try {
                android.graphics.BitmapFactory.Options opts = new android.graphics.BitmapFactory.Options();
                opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
                logoBitmap = BitmapFactory.decodeStream(context.getAssets().open("blackveil_logo.png"), null, opts);
            } catch (Throwable ignore) {
                logoBitmap = null;
            }
        }
        return logoBitmap;
    }

    public static synchronized Drawable getBackground(Context context) {
        if (backgroundDrawable != null) {
            return backgroundDrawable;
        }
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(context.getAssets().open("blackveil_bg.jpg"), null, bounds);
            int sample = 1;
            int maxW = Math.max(720, context.getResources().getDisplayMetrics().widthPixels);
            while (bounds.outWidth / (sample * 2) >= maxW) {
                sample *= 2;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = sample;
            opts.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap bmp = BitmapFactory.decodeStream(context.getAssets().open("blackveil_bg.jpg"), null, opts);
            if (bmp == null) {
                return null;
            }
            backgroundDrawable = new BitmapDrawable(context.getResources(), bmp);
            backgroundDrawable.setGravity(Gravity.FILL);
        } catch (Throwable ignore) {
            return null;
        }
        return backgroundDrawable;
    }
}
