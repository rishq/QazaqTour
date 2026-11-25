package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o430 {
    public n430 a;

    public o430(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new m430(k430.b(i, interpolator, j));
        } else {
            this.a = new j430(i, interpolator, j);
        }
    }

    public static void a(View view, bi4 bi4Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            m430.h(view, bi4Var);
        } else {
            j430.k(view, bi4Var);
        }
    }
}
