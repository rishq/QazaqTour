package defpackage;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v7 {
    public static final v7 e = new v7(1, (CharSequence) null);
    public static final v7 f = new v7(2, (CharSequence) null);
    public static final v7 g;
    public static final v7 h;
    public static final v7 i;
    public static final v7 j;
    public static final v7 k;
    public static final v7 l;
    public static final v7 m;
    public static final v7 n;
    public static final v7 o;
    public static final v7 p;
    public static final v7 q;
    public static final v7 r;
    public static final v7 s;
    public final Object a;
    public final int b;
    public final Class c;
    public final t8 d;

    static {
        new v7(4, (CharSequence) null);
        new v7(8, (CharSequence) null);
        g = new v7(16, (CharSequence) null);
        h = new v7(32, (CharSequence) null);
        i = new v7(64, (CharSequence) null);
        j = new v7(128, (CharSequence) null);
        new v7(256, m8.class);
        new v7(512, m8.class);
        new v7(1024, n8.class);
        new v7(2048, n8.class);
        k = new v7(4096, (CharSequence) null);
        l = new v7(8192, (CharSequence) null);
        new v7(16384, (CharSequence) null);
        new v7(32768, (CharSequence) null);
        new v7(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM, (CharSequence) null);
        new v7(131072, r8.class);
        m = new v7(262144, (CharSequence) null);
        n = new v7(524288, (CharSequence) null);
        o = new v7(ByteChannelKt.CHANNEL_MAX_SIZE, (CharSequence) null);
        new v7(2097152, s8.class);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, p8.class);
        p = new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        q = new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        r = new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        s = new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new v7(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new v7(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new v7(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new v7(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, q8.class);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, o8.class);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
        new v7(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
        new v7(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new v7(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new v7(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new v7(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new v7(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new v7(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new v7(i2 >= 34 ? x7.b() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        new v7(bn3.a() ? z7.a() : null, R.id.ALT, null, null, null);
    }

    public v7(Object obj, int i2, CharSequence charSequence, t8 t8Var, Class cls) {
        this.b = i2;
        this.d = t8Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof v7)) {
            return false;
        }
        Object obj2 = ((v7) obj).a;
        Object obj3 = this.a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strD = b8.d(this.b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strD);
        return sb.toString();
    }

    public v7(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public v7(int i2, CharSequence charSequence) {
        this(null, i2, charSequence, null, null);
    }
}
