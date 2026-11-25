package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import ch.qos.logback.classic.Level;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static Context a(Context context, String str) {
        return context.createAttributionContext(str);
    }

    public static Icon b(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static String c(Context context) {
        return context.getAttributionTag();
    }

    public static String d(Context context) {
        return context.getAttributionTag();
    }

    public static int e(Activity activity) {
        View decorView;
        int iHeight;
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return activity.getResources().getDisplayMetrics().heightPixels;
        }
        WeakHashMap weakHashMap = tj20.a;
        i530 i530VarA = mj20.a(decorView);
        if (i530VarA == null) {
            return activity.getResources().getDisplayMetrics().heightPixels;
        }
        zng zngVarI = i530VarA.a.i(519);
        zngVarI.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            iHeight = activity.getWindowManager().getCurrentWindowMetrics().getBounds().height();
        } else {
            Point point = new Point();
            activity.getWindowManager().getDefaultDisplay().getRealSize(point);
            iHeight = point.y;
        }
        return (iHeight - zngVarI.b) - zngVarI.d;
    }

    public static String f(NotificationChannel notificationChannel) {
        return notificationChannel.getConversationId();
    }

    public static final Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getFrameAtTime(j, i);
        }
        MediaMetadataRetriever.BitmapParams bitmapParams = new MediaMetadataRetriever.BitmapParams();
        bitmapParams.setPreferredConfig(config);
        return mediaMetadataRetriever.getFrameAtTime(j, i, bitmapParams);
    }

    public static NotificationChannel h(NotificationManager notificationManager, String str, String str2) {
        return notificationManager.getNotificationChannel(str, str2);
    }

    public static String i(NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }

    public static String j(NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }

    public static final Bitmap k(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, i2, i3);
        }
        MediaMetadataRetriever.BitmapParams bitmapParams = new MediaMetadataRetriever.BitmapParams();
        bitmapParams.setPreferredConfig(config);
        return mediaMetadataRetriever.getScaledFrameAtTime(j, i, i2, i3, bitmapParams);
    }

    public static void l(NotificationChannel notificationChannel) {
        notificationChannel.isImportantConversation();
    }

    public static boolean m(Activity activity) {
        Configuration configuration = activity.getResources().getConfiguration();
        configuration.getClass();
        return configuration.orientation == 2 && configuration.smallestScreenWidthDp < 600;
    }

    public static final void n(bqj bqjVar, u0v u0vVar) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            ActivityManager activityManager = (ActivityManager) u0vVar.invoke();
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                fctVar = memoryInfo;
            } else {
                fctVar = null;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        ActivityManager.MemoryInfo memoryInfo2 = (ActivityManager.MemoryInfo) (fctVar instanceof fct ? null : fctVar);
        if (memoryInfo2 != null) {
            long j = memoryInfo2.totalMem;
            if (j > 0) {
                bqjVar.put("mem-available-pct", String.valueOf(gmk.c((memoryInfo2.availMem * 100.0d) / j)));
                if (memoryInfo2.lowMemory) {
                    bqjVar.put("low-memory", "true");
                }
            }
        }
    }

    public static final void o(bqj bqjVar, u0v u0vVar, hct hctVar) {
        PowerManager powerManager;
        Object fctVar;
        String strValueOf;
        if (!hctVar.z(29) || (powerManager = (PowerManager) u0vVar.invoke()) == null) {
            return;
        }
        int currentThermalStatus = powerManager.getCurrentThermalStatus();
        if (currentThermalStatus != 0) {
            switch (currentThermalStatus) {
                case 0:
                    strValueOf = "none";
                    break;
                case 1:
                    strValueOf = "light";
                    break;
                case 2:
                    strValueOf = "moderate";
                    break;
                case 3:
                    strValueOf = "severe";
                    break;
                case 4:
                    strValueOf = "critical";
                    break;
                case 5:
                    strValueOf = "emergency";
                    break;
                case 6:
                    strValueOf = "shutdown";
                    break;
                default:
                    strValueOf = String.valueOf(currentThermalStatus);
                    break;
            }
            bqjVar.put("thermal-status", strValueOf);
        }
        if (hctVar.z(30)) {
            try {
                ect ectVar = gct.c;
                fctVar = Float.valueOf(powerManager.getThermalHeadroom(0));
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            Float f = (Float) fctVar;
            if (f == null || Math.abs(f.floatValue()) > Float.MAX_VALUE) {
                return;
            }
            long jC = gmk.c(f.floatValue() * 100.0f);
            if (jC > 100) {
                jC = 100;
            }
            bqjVar.put("thermal-headroom-pct", String.valueOf(jC));
        }
    }

    public static boolean p(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.quickReject(f, f2, f3, f4);
    }

    public static boolean q(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean r(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }

    public static void s(NotificationChannel notificationChannel, String str, String str2) {
        notificationChannel.setConversationId(str, str2);
    }

    public static void t(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    public static void u(Outline outline, v71 v71Var) {
        if (v71Var instanceof v71) {
            outline.setPath(v71Var.a);
        } else {
            k530.o("Unable to obtain android.graphics.Path");
        }
    }

    public static void v(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            sm30.u("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    public static final int w(ut3 ut3Var, xtu xtuVar) {
        if (ut3Var instanceof cg9) {
            return ((cg9) ut3Var).c;
        }
        int i = j.a[xtuVar.ordinal()];
        if (i == 1) {
            return Level.ALL_INT;
        }
        if (i == 2) {
            return Integer.MAX_VALUE;
        }
        k530.a();
        return 0;
    }

    public static void x(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            uwm.R("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
