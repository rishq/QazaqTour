package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jfl {
    public static final void a(f7v f7vVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        f7vVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2046871453);
        int i2 = i | (wceVar.j(f7vVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, ry8.d.e(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarN, 0.0f, y29.H, 1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            boolean zJ = wceVar.j(f7vVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new v5k(f7vVar, function1, (byte) 20);
                wceVar.R0(objO0);
            }
            p45.f(null, null, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar, 0, 491);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi(f7vVar, function1, o7lVar2, i, (byte) 7);
        }
    }
}
