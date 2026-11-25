package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ky6 {
    public static final float a;

    static {
        y29 y29Var = y29.a;
        a = y29.G;
    }

    public static final void a(qx6 qx6Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1827067543);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(qx6Var) : wceVar.j(qx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e250.c(o7lVar, null, false, szr.K(189711315, wceVar, new vr(qx6Var, function1, (byte) 12)), wceVar, ((i2 >> 6) & 14) | 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) qx6Var, (Object) function1, (Object) o7lVar, i, (byte) 19);
        }
    }
}
