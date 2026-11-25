package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ak2 {
    public static final float a;
    public static final float b;

    static {
        mx8 mx8Var = zfx.a;
        y29 y29Var = zfx.b;
        y29Var.getClass();
        a = y29.u;
        y29Var.getClass();
        b = y29.E;
    }

    public static final void a(zg2 zg2Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wa1 wa1Var;
        qa0 qa0Var;
        o7l o7lVarJ0;
        zg2Var.getClass();
        boolean z2 = zg2Var.c;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1907232729);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(zg2Var) : wceVar.j(zg2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var4);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var5);
            l7l l7lVar = l7l.b;
            if (z2) {
                wceVar.F0(1418428978);
                j62.d((i2 >> 3) & 126, wceVar, ut3.J0(l7lVar, 0.0f, b, 0.0f, 0.0f, 13).d(new e0g(ia3Var)), function0, z);
                wceVar.w(false);
            } else {
                wceVar.F0(1418687487);
                wceVar.w(false);
            }
            if (z2) {
                wa1Var = wa1Var5;
                qa0Var = qa0Var2;
                o7lVarJ0 = o7lVar;
            } else {
                wa1Var = wa1Var5;
                qa0Var = qa0Var2;
                o7lVarJ0 = ut3.J0(o7lVar, 0.0f, a + b, 0.0f, 0.0f, 13);
            }
            x05 x05VarA2 = v05.a(g42Var, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var2);
            h7z.f(wceVar, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var);
            p510.b(null, wceVar, 0);
            b(0, wceVar, zg2Var.d ? yhv.c(l7lVar, false, f6.e) : l7lVar, zg2Var.a, zg2Var.b);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) zg2Var, z, (Object) function0, (Object) o7lVar, i, (byte) 2);
        }
    }

    public static final void b(int i, rk5 rk5Var, o7l o7lVar, bpy bpyVar, cpy cpyVar) {
        cpy cpyVar2;
        float f;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1953865088);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = cpyVar != null;
            vlf vlfVar = vlf.u;
            if (z) {
                zfx.b.getClass();
                f = y29.E;
            } else {
                zfx.b.getClass();
                f = y29.z;
            }
            vlfVar.y(bpyVar, ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, f, 7), new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 1000);
            if (cpyVar == null) {
                wceVar.F0(2097368048);
                wceVar.w(false);
                cpyVar2 = cpyVar;
            } else {
                wceVar.F0(2097368049);
                cpyVar2 = cpyVar;
                vlfVar.I(cpyVar2, ut3.J0(phw.e(l7l.b, 1.0f), 0.0f, 0.0f, 0.0f, y29.z, 7), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1000);
                wceVar.w(false);
            }
        } else {
            cpyVar2 = cpyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zj2(bpyVar, o7lVar, cpyVar2, i);
        }
    }
}
