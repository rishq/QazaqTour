package defpackage;

import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tor {
    static {
        isg.H(new joh("BLM", "Bureau of Land Management (BLM)", -1652657), new joh("USFS", "U.S. Forest Service (USFS)", -12345273), new joh("FWS", "Fish and Wildlife Service (FWS)", -13860936));
    }

    public static final void a(joh johVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1002974660);
        int i2 = (wceVar.h(johVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.k);
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            rj3.a(yg8.n(uq50.m(hzg.i(phw.n(l7lVar, 14.0f), owtVarB), 1.0f, t09.d.d(wceVar), owtVarB), johVar.d, bb20.k), wceVar, 0);
            vlf.u.I(dpy.f(johVar.a), null, null, f29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(johVar, o7lVar2, i, (byte) 28);
        }
    }

    public static final void b(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1833804256);
        int i2 = (wceVar.h(o7lVar) ? 32 : 16) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = al6.i;
            ja3 ja3Var = jy9.m;
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, w19.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarN, y29.D, y29.C);
            idu iduVarA = hdu.a(vlfVar, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            gh5Var.invoke(kdu.a, wceVar, 54);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(gh5Var, o7lVar, i);
        }
    }

    public static final void c(uor uorVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        uorVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1681110327);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(uorVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar3 = o7lVar;
            if (uorVar.b) {
                wceVar.F0(1656057501);
                d(uorVar.a, function0, o7lVar3, wceVar, i3 & 1008, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1656238169);
                wceVar.w(false);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 6, i, i2, o7lVar2, (Object) uorVar, (Object) function0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void d(tfg tfgVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        Object objO0;
        pk5 pk5Var;
        hqw hqwVar;
        vuh vuhVar;
        Object objO1;
        tfgVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1469596814);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                l7lVar = l7l.b;
                if (i4 != 0) {
                    o7lVar2 = l7lVar;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.b(0);
                    wceVar.R0(objO0);
                }
                hqwVar = (hqw) objO0;
                List listF0 = CollectionsKt.F0(3, tfgVar);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                o7l o7lVarB = phw.b(new uvh(1.0f, true), 0.0f, ln1.s0(wceVar, hqwVar.g()), 1);
                zfx.b.getClass();
                float f = y29.l;
                b(6, szr.K(-41561090, wceVar, new ege(listF0, (byte) 2)), wceVar, hzg.i(o7lVarB, pwt.d(f, 0.0f, 0.0f, f, 6)));
                e78.d(wceVar, phw.r(l7lVar, 1.0f));
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new g32(hqwVar, (byte) 29);
                    wceVar.R0(objO1);
                }
                e(((i3 >> 3) & 14) | 48, wceVar, eo1.F(l7lVar, (Function1) objO1), function0);
                wceVar.w(true);
            } else {
                wceVar.w0();
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 5, i, i2, o7lVar3, (Object) tfgVar, (Object) function0);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar2 = l7lVar;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqwVar = (hqw) objO0;
            List listF1 = CollectionsKt.F0(3, tfgVar);
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            o7l o7lVarB2 = phw.b(new uvh(1.0f, true), 0.0f, ln1.s0(wceVar, hqwVar.g()), 1);
            zfx.b.getClass();
            float f2 = y29.l;
            b(6, szr.K(-41561090, wceVar, new ege(listF1, (byte) 2)), wceVar, hzg.i(o7lVarB2, pwt.d(f2, 0.0f, 0.0f, f2, 6)));
            e78.d(wceVar, phw.r(l7lVar, 1.0f));
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new g32(hqwVar, (byte) 29);
                wceVar.R0(objO1);
            }
            e(((i3 >> 3) & 14) | 48, wceVar, eo1.F(l7lVar, (Function1) objO1), function0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7lVar3 = o7lVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 5, i, i2, o7lVar3, (Object) tfgVar, (Object) function0);
        }
    }

    public static final void e(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(41939782);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.l;
            o7l o7lVarI = hzg.i(o7lVar, pwt.d(0.0f, f, f, 0.0f, 9));
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new zyp(function0, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            b(6, e250.c, wceVar, androidx.compose.foundation.b.c(o7lVarI, false, null, null, (Function0) objO0, 15));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 19);
        }
    }
}
