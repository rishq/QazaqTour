package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rgb {
    public static final void a(o7l o7lVar, boolean z, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1023580733);
        int i2 = i | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            j740.g(z, o7lVar, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(1399546981, wceVar, new l9(gh5Var, (byte) 3)), wceVar, ((i2 >> 3) & 14) | 200064 | ((i2 << 3) & SyslogConstants.LOG_ALERT), 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) o7lVar, z, (Object) gh5Var, i, (byte) 12);
        }
    }

    public static final void b(ugb ugbVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1924801371);
        int i2 = (wceVar.h(ugbVar) ? 32 : 16) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            a(fk3.a.a(l7l.b, jy9.j), ugbVar instanceof tgb, szr.K(-817092608, wceVar, new qgb(ugbVar)), wceVar, 384);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qgb(ugbVar, i);
        }
    }

    public static final void c(vgb vgbVar, gxs gxsVar, o7l o7lVar, rk5 rk5Var, int i) {
        vgbVar.getClass();
        gxsVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1599375562);
        int i2 = (wceVar.h(vgbVar) ? 4 : 2) | i | (wceVar.h(gxsVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarI0 = ut3.I0(o7lVar, 24.0f, 8.0f, 24.0f, 16.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            if (vgbVar.a) {
                wceVar.F0(-1673157444);
                vlf.r.P(0, 0, wceVar, fk3.a.a(l7l.b, jy9.i), gxsVar.a);
                wceVar.w(false);
            } else {
                wceVar.F0(-1673003374);
                wceVar.w(false);
            }
            b(vgbVar.b, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(vgbVar, gxsVar, o7lVar, i, (byte) 20);
        }
    }

    public static final void d(zgb zgbVar, mgb mgbVar, o7l o7lVar, xq1 xq1Var, rk5 rk5Var, int i) {
        int i2;
        zgbVar.getClass();
        mgbVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(499509748);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zgbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(mgbVar) : wceVar.j(mgbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(xq1Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(ut3.I0(o7lVar, 24.0f, 8.0f, 24.0f, 16.0f), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            boolean z = zgbVar.d;
            boolean z2 = zgbVar.a.c;
            l7l l7lVar = l7l.b;
            fk3 fk3Var = fk3.a;
            if (z) {
                wceVar.F0(-506782465);
                zfx.b.getClass();
                s9j.a(0, 0, wceVar, fk3Var.a(ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), jy9.d));
                wceVar.w(false);
            } else {
                wceVar.F0(-506589304);
                wceVar.w(false);
            }
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.e);
            x05 x05VarA = v05.a(al6.d, jy9.q, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            zfx.b.getClass();
            a(ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), z2, szr.K(-1449997419, wceVar, new pgb(zgbVar, mgbVar)), wceVar, 384);
            if (xq1Var == null) {
                wceVar.F0(-715672523);
                wceVar.w(false);
            } else {
                wceVar.F0(-715672522);
                a(ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), z2, szr.K(474320752, wceVar, new br1(xq1Var)), wceVar, 384);
                wceVar.w(false);
            }
            a(ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), zgbVar.b.a, szr.K(-407634804, wceVar, new pgb(mgbVar, zgbVar)), wceVar, 384);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) zgbVar, (Object) mgbVar, (Object) o7lVar, (Object) xq1Var, i, (byte) 18);
        }
    }
}
