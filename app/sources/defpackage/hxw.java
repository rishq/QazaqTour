package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hxw {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final ch8 a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        j39 j39Var = (j39) wceVar.n(lm5.h);
        boolean zE = wceVar.e(j39Var.b());
        Object objO0 = wceVar.o0();
        if (zE || objO0 == qk5.a) {
            objO0 = new ch8(new c6j(j39Var));
            wceVar.R0(objO0);
        }
        return (ch8) objO0;
    }
}
