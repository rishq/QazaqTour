package defpackage;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x7 {
    public static final void a(CursorAnchorInfo.Builder builder, eny enyVar, zis zisVar) {
        if (zisVar.g()) {
            return;
        }
        tel telVar = enyVar.b;
        int i = telVar.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iD = ixr.d(telVar.e(zisVar.b), 0, i);
        int iD2 = ixr.d(telVar.e(zisVar.d), 0, i);
        if (iD > iD2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(enyVar.f(iD), telVar.f(iD), enyVar.g(iD), telVar.b(iD));
            if (iD == iD2) {
                return;
            } else {
                iD++;
            }
        }
    }

    public static AccessibilityNodeInfo.AccessibilityAction b() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(z);
    }
}
