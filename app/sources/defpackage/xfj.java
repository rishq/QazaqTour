package defpackage;

import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xfj {
    public static final List a = iz4.j(Integer.valueOf(R.drawable.plant_example_1), Integer.valueOf(R.drawable.plant_example_2), Integer.valueOf(R.drawable.plant_example_3));

    public static final void a(int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1513659493);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2;
        boolean z = false;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            d(szr.K(190079025, wceVar, new x25((byte) 6, i, z)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, i2, (byte) 7);
        }
    }

    public static final void b(List list, int i, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        cpy bpyVar;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(647599898);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            o7l o7lVarC = b.c(yg8.n(hzg.i(o7lVar, pwt.b(y29.m)), ry8.d.d(wceVar), bb20.k), false, uq50.d0(wceVar, R.string.observation_logbook_entry_click_action), new put(0), function0, 9);
            float f = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarC, f, f, f, y29.D);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            int i4 = i3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar2 = new bpy(R.string.observation_logbook_button_explore);
            riy riyVar = riy.Size100;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar2, new uvh(1.0f, true), null, l29Var, riyVar, null, null, 2, 1, null, wceVar, 113270784, 0, 612);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.z, null, null, m8g.ExtraSmall, l29Var, wceVar, 3120, 4);
            wceVar.w(true);
            c(list, wceVar, i4 & 14);
            if (i == 0) {
                wceVar.F0(1194640733);
                wceVar.w(false);
                bpyVar = new bpy(R.string.observation_button_explore);
            } else {
                wceVar.F0(1194643018);
                apy apyVarF = dpy.f(uq50.V(R.plurals.observation_sighting_count, i, new Object[]{Integer.valueOf(i)}, wceVar));
                wceVar.w(false);
                bpyVar = apyVarF;
            }
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2((byte) 4, i, i2, (Object) list, (Object) function0, (Object) o7lVar);
        }
    }

    public static final void c(List list, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(364330445);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.A;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new r3j((byte) 4);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarE, (Function1) objO0);
            boolean zE = wceVar.e(f);
            Object objO1 = wceVar.o0();
            if (zE || objO1 == pk5Var) {
                objO1 = new wfj(f, (byte) 0);
                wceVar.R0(objO1);
            }
            mok mokVar = (mok) objO1;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (list.isEmpty()) {
                wceVar.F0(-1991244723);
                Iterator it = a.iterator();
                while (it.hasNext()) {
                    a(((Number) it.next()).intValue(), wceVar, 0);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(-1991140594);
                Iterator it2 = CollectionsKt.F0(3, list).iterator();
                while (it2.hasNext()) {
                    e((String) it2.next(), wceVar, 0);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dic(list, i, (byte) 1);
        }
    }

    public static final void d(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1542175763);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarD, pwt.b(y29.l)), wy8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i, (byte) 19);
        }
    }

    public static final void e(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1071233522);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            d(szr.K(-1721743654, wceVar, new v94(str, (byte) 11)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 12);
        }
    }
}
