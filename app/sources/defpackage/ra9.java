package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ra9 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;

    static {
        y29 y29Var = y29.a;
        a = y29.m;
        b = 3.0f;
        c = 6.0f;
        d = 32.0f;
        e = 72.0f + 12.0f;
    }

    public static final void a(qa9 qa9Var, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l7l l7lVar;
        qa9Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1181589182);
        int i2 = i | (wceVar.h(qa9Var) ? 4 : 2) | 48 | (wceVar.i(z) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = qa9Var instanceof pa9;
            l7l l7lVar2 = l7l.b;
            if (z2) {
                wceVar.F0(-828387626);
                l7lVar = l7lVar2;
                oo3.h(cn3.o0(((pa9) qa9Var).a, wceVar, 0), null, phw.o(l7lVar2, 250.0f, 100.0f), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                if (!(qa9Var instanceof oa9)) {
                    throw yjx.p(wceVar, 1635845016, false);
                }
                wceVar.F0(-828044177);
                oa9 oa9Var = (oa9) qa9Var;
                elj eljVarV = shj.V(oa9Var.b, wceVar, 0);
                o7l o7lVarQ0 = ln1.q0(phw.n(l7lVar, e), 6.0f, 0.0f, 2);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarQ0);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                b2p b2pVarO0 = cn3.o0(oa9Var.a, wceVar, 0);
                o7l o7lVarN = phw.n(l7lVar, 72.0f);
                float f = a;
                o7l o7lVarI = hzg.i(isg.X(o7lVarN, c, pwt.b(f), false, 28), pwt.b(f));
                mx8 mx8Var = zfx.a;
                py8 py8Var = py8.d;
                oo3.h(b2pVarO0, null, uq50.m(o7lVarI, b, py8Var.d(wceVar), pwt.b(f)), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                e78.b(eljVarV, yg8.n(hzg.i(fk3.a.a(phw.n(l7lVar, d), jy9.k), pwt.a), py8Var.d(wceVar), bb20.k), false, z ? Integer.MAX_VALUE : 1, null, wceVar, 0, 0, 4194236);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) qa9Var, (Object) o7lVar2, z, i, (byte) 11);
        }
    }
}
