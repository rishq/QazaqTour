package defpackage;

import androidx.compose.foundation.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class qyc {
    public static final owt a = pwt.b(16.0f);

    public static final void a(int i, long j, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(693064329);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            cz8.d.d(wceVar);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = pqw.b(new bwc((byte) 3));
                wceVar.R0(objO0);
            }
            o7l o7lVarG = phw.g(phw.r(o7lVar, ((fp9) ((w5x) objO0).getValue()).b), 32.0f);
            owt owtVar = a;
            o7l o7lVarC = b.c(hzg.i(yg8.n(o7lVarG, j, owtVar), owtVar), false, null, null, function1, 15);
            idu iduVarA = hdu.a(new j42(4.0f, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1201741309);
            wceVar.w(false);
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(ex8.f, null, null, m8g.ExtraSmall, null, wceVar, 3120, 20);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pv1(function0, j, o7lVar, i, (byte) 1);
        }
    }
}
