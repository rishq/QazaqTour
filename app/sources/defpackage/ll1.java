package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static ll1 c;
    public yat a;

    public static synchronized ll1 a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return yat.f(i, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            ll1 ll1Var = new ll1();
            c = ll1Var;
            ll1Var.a = yat.c();
            yat yatVar = c.a;
            xh xhVar = new xh((byte) 1);
            synchronized (yatVar) {
                yatVar.e = xhVar;
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}
