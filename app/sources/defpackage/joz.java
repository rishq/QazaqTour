package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class joz {
    public static final l1r a = l1r.Large;

    public static final void a(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(810856032);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            vlf.u.y(cpyVar, o7lVar, null, null, riy.Size400, null, null, 0, 0, null, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT), 0, 1004);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bxt(cpyVar, o7lVar, i, (byte) 4);
        }
    }

    public static final void b(cpy cpyVar, koz kozVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-499292873);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(kozVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, uvhVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            float f = y29.A;
            l7l l7lVar = l7l.b;
            a(cpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), wceVar2, i2 & 14);
            int i3 = i2;
            vlf.u.y(new bpy(R.string.trail_details_category_included_with_membership), null, null, kozVar.getMembershipNoteColor(), riy.Size100, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            wceVar = wceVar2;
            wceVar.w(true);
            o7l o7lVarN = yg8.n(phw.n(l7lVar, a.m559getContainerSizeD9Ej5fM()), kozVar.getLogoBackgroundColor().a(wceVar, 0).a, pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            c(kozVar, wceVar, (i3 >> 3) & 14);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 28, i, o7lVar, cpyVar, kozVar);
        }
    }

    public static final void c(koz kozVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1192901516);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(kozVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int i3 = ioz.a[kozVar.ordinal()];
            if (i3 == 1) {
                wceVar.F0(1169807303);
                ofj ofjVar = ofj.p;
                mx8 mx8Var = mx8.a;
                fx8 fx8Var = fx8.w;
                m8g m8gVar = m8g.Small;
                mx8 mx8Var2 = zfx.a;
                ofjVar.o(fx8Var, null, null, m8gVar, iz8.d, wceVar, 3120, 4);
                wceVar.w(false);
            } else {
                if (i3 != 2) {
                    throw yjx.p(wceVar, -377908813, false);
                }
                wceVar.F0(-377897287);
                h1r h1rVar = i1r.Companion;
                i1r i1rVar = i1r.Peak;
                h1rVar.getClass();
                h1r.a(i1rVar).a(phw.n(l7l.b, a.m560getIconSizeD9Ej5fM()), wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(kozVar, i, (byte) 4);
        }
    }

    public static final void d(cpy cpyVar, oxz oxzVar, o7l o7lVar, rk5 rk5Var, int i) {
        koz kozVar;
        cpyVar.getClass();
        oxzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-234663067);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i | (wceVar.h(oxzVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = oxzVar instanceof nxz;
            if (z) {
                wceVar.F0(2122066021);
                a(cpyVar, phw.e(o7lVar, 1.0f), wceVar, i2 & 14);
                wceVar.w(false);
            } else {
                gxz gxzVar = gxz.a;
                if (!oxzVar.equals(gxzVar) && !(oxzVar instanceof jxz)) {
                    throw yjx.p(wceVar, 2122064239, false);
                }
                wceVar.F0(2122071146);
                if (oxzVar.equals(hxz.a)) {
                    kozVar = koz.Peak;
                } else {
                    if (!oxzVar.equals(ixz.a) && !oxzVar.equals(gxzVar) && !z) {
                        k530.a();
                        return;
                    }
                    kozVar = koz.Default;
                }
                b(cpyVar, kozVar, o7lVar, wceVar, i2 & 910);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(cpyVar, oxzVar, o7lVar, i, (byte) 10);
        }
    }
}
