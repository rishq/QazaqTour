package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nc30 {
    public static lc30 a(gc30 gc30Var) {
        ufx ufxVar;
        if (gc30Var == null) {
            return jc30.a;
        }
        apy apyVarF = dpy.f(gc30Var.b);
        apy apyVarF2 = dpy.f(gc30Var.c);
        apy apyVarF3 = dpy.f(gc30Var.d);
        tc30 tc30VarV = zfj.V(gc30Var.e);
        tc30 tc30VarV2 = zfj.V(gc30Var.f);
        int i = mc30.a[gc30Var.g.ordinal()];
        if (i == 1) {
            mx8 mx8Var = zfx.a;
            ufxVar = ay8.d;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            mx8 mx8Var2 = zfx.a;
            ufxVar = py8.d;
        }
        sc30 sc30Var = gc30Var.h;
        return new kc30(apyVarF, apyVarF2, apyVarF3, tc30VarV, tc30VarV2, ufxVar, sc30Var != null ? zfj.V(sc30Var) : null);
    }
}
