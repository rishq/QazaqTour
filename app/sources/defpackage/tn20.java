package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tn20 {
    public static final vn20 a;
    public static final txx b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new wn20();
        } else {
            a = new vn20();
        }
        b = new txx(Float.class, "translationAlpha", (byte) 1);
        new txx(Rect.class, "clipBounds", (byte) 2);
    }

    public static float a(View view) {
        return a.H(view);
    }

    public static void b() {
        a.getClass();
    }

    public static void c(View view, int i, int i2, int i3, int i4) {
        a.a0(view, i, i2, i3, i4);
    }

    public static void d(View view, float f) {
        a.Q(view, f);
    }

    public static void e(View view, int i) {
        a.b0(view, i);
    }
}
