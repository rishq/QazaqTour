package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rj3 {
    public static final nhl a = b(true);
    public static final nhl b = b(false);
    public static final uj3 c = new uj3(jy9.c, false);
    public static final qj3 d = qj3.b;

    public static final void a(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-211209833);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(wceVar.N());
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            q2q q2qVarP = wceVar.P();
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, d, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pj3(o7lVar, i, b2);
        }
    }

    public static final nhl b(boolean z) {
        nhl nhlVar = new nhl(9);
        ka3 ka3Var = jy9.c;
        nhlVar.l(ka3Var, new uj3(ka3Var, z));
        ka3 ka3Var2 = jy9.d;
        nhlVar.l(ka3Var2, new uj3(ka3Var2, z));
        ka3 ka3Var3 = jy9.e;
        nhlVar.l(ka3Var3, new uj3(ka3Var3, z));
        ka3 ka3Var4 = jy9.f;
        nhlVar.l(ka3Var4, new uj3(ka3Var4, z));
        ka3 ka3Var5 = jy9.g;
        nhlVar.l(ka3Var5, new uj3(ka3Var5, z));
        ka3 ka3Var6 = jy9.h;
        nhlVar.l(ka3Var6, new uj3(ka3Var6, z));
        ka3 ka3Var7 = jy9.i;
        nhlVar.l(ka3Var7, new uj3(ka3Var7, z));
        ka3 ka3Var8 = jy9.j;
        nhlVar.l(ka3Var8, new uj3(ka3Var8, z));
        ka3 ka3Var9 = jy9.k;
        nhlVar.l(ka3Var9, new uj3(ka3Var9, z));
        return nhlVar;
    }

    public static final mok c(zy zyVar, boolean z) {
        mok mokVar = (mok) (z ? a : b).g(zyVar);
        return mokVar == null ? new uj3(zyVar, z) : mokVar;
    }

    public static final void d(idq idqVar, jdq jdqVar, znk znkVar, huh huhVar, int i, int i2, zy zyVar) {
        zy zyVar2;
        Object objR = znkVar.r();
        oj3 oj3Var = objR instanceof oj3 ? (oj3) objR : null;
        idq.n(idqVar, jdqVar, ((oj3Var == null || (zyVar2 = oj3Var.p) == null) ? zyVar : zyVar2).a((((long) jdqVar.b) << 32) | (((long) jdqVar.c) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), huhVar));
    }

    public static final uj3 e(zy zyVar, boolean z, rk5 rk5Var, int i) {
        if (Intrinsics.f(zyVar, jy9.c) && !z) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(244332343);
            wceVar.C();
            return c;
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(244380021);
        boolean z2 = ((((i & 14) ^ 6) > 4 && wceVar2.h(zyVar)) || (i & 6) == 4) | ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.i(z)) || (i & 48) == 32);
        Object objO0 = wceVar2.o0();
        if (z2 || objO0 == qk5.a) {
            objO0 = new uj3(zyVar, z);
            wceVar2.R0(objO0);
        }
        uj3 uj3Var = (uj3) objO0;
        wceVar2.C();
        return uj3Var;
    }
}
