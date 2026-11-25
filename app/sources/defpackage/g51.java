package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g51 {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(g2o g2oVar, o7l o7lVar, long j, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1776202187);
        int i3 = (wceVar.h(g2oVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16) | 128;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                wceVar.w0();
                i2 = i3 & (-897);
            }
            wceVar.x();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new w1(g2oVar, (byte) 12);
                wceVar.R0(objO0);
            }
            coj.j(g2oVar, jy9.d, szr.K(-1653527038, wceVar, new c51(j, yhv.c(o7lVar, false, (Function1) objO0))), wceVar, i4 | 432);
        } else {
            wceVar.w0();
        }
        long j2 = j;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d51(g2oVar, o7lVar, j2, i);
        }
    }

    public static final void b(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(694251107);
        int i4 = i2 & 1;
        byte b = 2;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            e78.d(wceVar, yg8.y(phw.o(o7lVar, a, 25.0f), new n9(((boy) wceVar.n(coy.a)).a, b)));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 0, i, i2, o7lVar);
        }
    }
}
