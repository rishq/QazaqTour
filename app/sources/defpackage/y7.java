package defpackage;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.BackEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y7 {
    public static final vul a(BackEvent backEvent) {
        backEvent.getClass();
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new vul(Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L, backEvent.getProgress(), touchX, touchY, backEvent.getSwipeEdge());
    }

    public static int b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getChecked();
    }

    public static boolean c(NotificationManager notificationManager) {
        return notificationManager.canPostPromotedNotifications();
    }

    public static int d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExpandedState();
    }

    public static CharSequence e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getSupplementalDescription();
    }

    public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isFieldRequired();
    }

    public static void g(ActivityOptions activityOptions, boolean z) {
        activityOptions.setAllowPassThroughOnTouchOutside(z);
    }

    public static void h(Notification.Builder builder, String str) {
        builder.setShortCriticalText(str);
    }

    public static final rry i(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        thread.getClass();
        stackTraceElementArr.getClass();
        String name = thread.getName();
        int priority = thread.getPriority();
        int length = stackTraceElementArr.length;
        List listR = w52.R(Math.min(500, i), stackTraceElementArr);
        ArrayList arrayList = new ArrayList(jz4.q(10, listR));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(((StackTraceElement) it.next()).toString());
        }
        return new rry(Build.VERSION.SDK_INT >= 36 ? thread.threadId() : thread.getId(), thread.getState(), name, priority, arrayList, length);
    }
}
