package defpackage;

import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class saq {
    public static final long a = vz4.c(vz4.b, 0.6f);

    public static final void a(String str, y5q y5qVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        boolean z;
        boolean z2;
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(417407804);
        int i3 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(y5qVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarM = yg8.m(phw.e(o7lVar, 1.0f), ofj.M(iz4.j(new vz4(vz4.i), new vz4(a)), 0.0f, 0.0f, 14), null, 0.0f, 6);
            WeakHashMap weakHashMap = p530.x;
            o7l o7lVarJ0 = p45.j0(o7lVarM, new l9i(wsy.a(wceVar).l, 32 | z7j.e));
            float f = y29.G;
            o7l o7lVarJ1 = ut3.J0(ut3.H0(o7lVarJ0, f, 0.0f, 2), 0.0f, y29.I, 0.0f, f, 5);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ1);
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
            if (y5qVar == null && StringsKt.T(str)) {
                wceVar.F0(557502844);
                wceVar.w(false);
                z2 = true;
                i2 = 6;
            } else {
                wceVar.F0(556830144);
                idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7l.b);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                if (y5qVar == null) {
                    wceVar.F0(130747823);
                } else {
                    wceVar.F0(130747824);
                    p2j.n(y5qVar, null, wceVar, 0);
                }
                wceVar.w(false);
                if (StringsKt.T(str)) {
                    z = false;
                    wceVar.F0(131211739);
                    wceVar.w(false);
                } else {
                    wceVar.F0(130888285);
                    vlf vlfVar = vlf.u;
                    apy apyVar = new apy(str);
                    tiy tiyVar = tiy.Size100;
                    mx8 mx8Var = zfx.a;
                    z = false;
                    vlfVar.C(apyVar, tiyVar, null, null, null, f29.d, 2, 1, null, wceVar, 14155824, 0, 796);
                    wceVar.w(false);
                }
                z2 = true;
                wceVar.w(true);
                wceVar.w(z);
                i2 = 6;
            }
            hza.i(i2, gh5Var, wceVar, z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p(str, (Object) y5qVar, (Object) o7lVar, (Object) gh5Var, i, (byte) 19);
        }
    }

    public static final void b(String str, qbx qbxVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1764563190);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(qbxVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            j42 j42Var = new j42(y29.F, true, new b31((byte) 25));
            o7l o7lVarM = yg8.m(phw.e(o7lVar, 1.0f), ofj.M(iz4.j(new vz4(a), new vz4(vz4.i)), 0.0f, 0.0f, 14), null, 0.0f, 6);
            WeakHashMap weakHashMap = p530.x;
            o7l o7lVarH0 = ut3.H0(p45.j0(o7lVarM, new l9i(wsy.a(wceVar).l, 16 | z7j.e)), y29.G, 0.0f, 2);
            float f = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarH0, 0.0f, f, 0.0f, y29.H, 5);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            l7l l7lVar = l7l.b;
            e9j.y(qbxVar, phw.e(l7lVar, 1.0f), null, wceVar, ((i2 >> 3) & 14) | 48);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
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
            apy apyVar = new apy(str);
            riy riyVar = riy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.y(apyVar, ut3.J0(new uvh(1.0f, true), 0.0f, 0.0f, f, 0.0f, 11), null, f29.d, riyVar, null, null, 2, 1, null, wceVar, 113270784, 0, 612);
            if (function1 == null) {
                wceVar.F0(892740817);
                wceVar.w(false);
            } else {
                wceVar.F0(892740818);
                s2j.s(0, wceVar, ut3.J0(l7lVar, 0.0f, 0.0f, y29.C, 0.0f, 11), function1);
                wceVar.w(false);
            }
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar2.x(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.photo_story_accessibility_close_click_label), null, false, a8g.SMALL, null, y7g.b, function0, wceVar, ((i2 << 18) & 234881024) | 12779520, 88);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(str, qbxVar, function0, function1, o7lVar, i, HttpConstants.CR);
        }
    }
}
