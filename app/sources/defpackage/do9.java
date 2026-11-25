package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class do9 implements m7v {
    public static final do9 a = new do9();
    public static final k2z b = k2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_download_map;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Download", "Smart Downloads");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x01ec  */
    public final void e(fo9 fo9Var, rk5 rk5Var, int i) {
        byte b2;
        fo9 fo9Var2;
        boolean z;
        boolean zJ;
        Object objO0;
        fo9 fo9Var3 = fo9Var;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1504116090);
        int i2 = i | (wceVar.j(fo9Var3) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarU = hvo.u(fo9Var3.e, wceVar, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarY = o41.Y(phw.d(l7lVar, 1.0f));
            float f = y29.G;
            o7l o7lVarV = szr.V(ut3.F0(o7lVarY, f), szr.L(wceVar), 14);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarV, py8.d.d(wceVar), bb20.k);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            x05 x05VarA2 = v05.a(new j42(y29.E, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            b2 = 14;
            l7l l7lVar2 = l7lVar;
            float f2 = 1.0f;
            vlfVar.y(new apy("Current Smart Downloads"), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar.F0(1367061249);
            for (lmw lmwVar : (List) uhlVarU.getValue()) {
                o7l o7lVarE = phw.e(l7lVar2, f2);
                float f3 = y29.G;
                o7l o7lVarF0 = ut3.F0(o7lVarE, f3);
                idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarF0);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                l7l l7lVar3 = l7lVar2;
                vlfVar.I(new apy(lmwVar.b), new uvh(f2, true), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1004);
                jy9 jy9Var = jy9.r;
                o7l o7lVarJ0 = ut3.J0(l7lVar3, f3, 0.0f, 0.0f, 0.0f, 14);
                apy apyVar = new apy("Delete");
                if ((i2 & 14) != 4) {
                    fo9Var2 = fo9Var;
                    if (!wceVar.j(fo9Var2)) {
                        z = false;
                    }
                    zJ = z | wceVar.j(lmwVar);
                    objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new bp5((Object) fo9Var2, (Object) lmwVar, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    wce wceVar2 = wceVar;
                    jy9Var.y(apyVar, null, (Function0) objO0, o7lVarJ0, null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
                    wceVar = wceVar2;
                    wceVar.w(true);
                    l7lVar2 = l7lVar3;
                    f2 = 1.0f;
                } else {
                    fo9Var2 = fo9Var;
                }
                z = true;
                zJ = z | wceVar.j(lmwVar);
                objO0 = wceVar.o0();
                if (zJ) {
                    objO0 = new bp5((Object) fo9Var2, (Object) lmwVar, (byte) 28);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new bp5((Object) fo9Var2, (Object) lmwVar, (byte) 28);
                    wceVar.R0(objO0);
                }
                wce wceVar3 = wceVar;
                jy9Var.y(apyVar, null, (Function0) objO0, o7lVarJ0, null, false, false, null, null, 0, 0, wceVar3, 48, 4080);
                wceVar = wceVar3;
                wceVar.w(true);
                l7lVar2 = l7lVar3;
                f2 = 1.0f;
            }
            fo9Var3 = fo9Var;
            jwo.r(wceVar, false, true, true);
        } else {
            b2 = 14;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(this, fo9Var3, i, b2);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Download Toolbox";
    }
}
