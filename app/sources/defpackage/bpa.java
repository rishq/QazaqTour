package defpackage;

import androidx.compose.runtime.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bpa {
    public static final o210 a = new o210(ja1.x, ja1.y);
    public static final qzw b = uq50.b0(400.0f, 5, null);
    public static final qzw c;
    public static final qzw d;

    static {
        uq50.b0(400.0f, 5, null);
        Map map = hp20.a;
        c = uq50.b0(400.0f, 1, new mug(4294967297L));
        d = uq50.b0(400.0f, 1, new uug(4294967297L));
    }

    public static final o7l a(pp00 pp00Var, ipa ipaVar, w1b w1bVar, String str, rk5 rk5Var, int i, int i2) {
        ipa ipaVarU;
        wce wceVar;
        w1b w1bVarV;
        wce wceVar2;
        cp00 cp00Var;
        cp00 cp00Var2;
        cp00 cp00Var3;
        ah4 ah4Var;
        cp00 cp00VarN;
        cp00 cp00VarN2;
        pp00 pp00Var2;
        wce wceVar3;
        Object toaVar;
        ipa ipaVar2;
        w1b w1bVar2;
        o210 o210Var = szr.k;
        boolean z = (i2 & 4) != 0;
        wce wceVar4 = (wce) rk5Var;
        Object objO0 = wceVar4.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = qp.w;
            wceVar4.R0(objO0);
        }
        Function0 function0 = (Function0) objO0;
        if (z) {
            wceVar = (wce) rk5Var;
            wceVar.F0(-167965831);
            ipaVarU = u(pp00Var, ipaVar, wceVar, 0);
        } else {
            ipaVarU = ipaVar;
            wceVar = (wce) rk5Var;
            wceVar.F0(-167964673);
        }
        wceVar.C();
        ipa ipaVar3 = ipaVarU;
        if (z) {
            wceVar2 = (wce) rk5Var;
            wceVar2.F0(-167962954);
            w1bVarV = v(pp00Var, w1bVar, wceVar2, 0);
        } else {
            w1bVarV = w1bVar;
            wceVar2 = (wce) rk5Var;
            wceVar2.F0(-167961890);
        }
        wceVar2.C();
        w1b w1bVar3 = w1bVarV;
        rp00 rp00Var = ipaVar3.a;
        rp00 rp00Var2 = w1bVar3.a;
        rp00 rp00Var3 = ipaVar3.a;
        ah4 ah4Var2 = rp00Var3.c;
        boolean z2 = (rp00Var3.b == null && rp00Var2.b == null) ? false : true;
        boolean z3 = (ah4Var2 == null && rp00Var2.c == null) ? false : true;
        cp00 cp00VarN3 = null;
        if (z2) {
            wce wceVar5 = (wce) rk5Var;
            wceVar5.F0(-911488127);
            Object objO1 = wceVar5.o0();
            if (objO1 == pk5Var) {
                objO1 = str.concat(" slide");
                wceVar5.R0(objO1);
            }
            cp00 cp00VarN4 = hzg.n(pp00Var, o210Var, (String) objO1, wceVar5, 384, 0);
            wceVar5.C();
            cp00Var = cp00VarN4;
        } else {
            wce wceVar6 = (wce) rk5Var;
            wceVar6.F0(-911382324);
            wceVar6.C();
            cp00Var = null;
        }
        if (z3) {
            wce wceVar7 = (wce) rk5Var;
            wceVar7.F0(-911290533);
            o210 o210Var2 = szr.l;
            Object objO2 = wceVar7.o0();
            if (objO2 == pk5Var) {
                objO2 = str.concat(" shrink/expand");
                wceVar7.R0(objO2);
            }
            cp00 cp00VarN5 = hzg.n(pp00Var, o210Var2, (String) objO2, wceVar7, 384, 0);
            wceVar7.C();
            cp00Var2 = cp00VarN5;
        } else {
            wce wceVar8 = (wce) rk5Var;
            wceVar8.F0(-911179709);
            wceVar8.C();
            cp00Var2 = null;
        }
        if (z3) {
            wce wceVar9 = (wce) rk5Var;
            wceVar9.F0(-911106083);
            Object objO3 = wceVar9.o0();
            if (objO3 == pk5Var) {
                objO3 = str.concat(" InterruptionHandlingOffset");
                wceVar9.R0(objO3);
            }
            cp00 cp00VarN6 = hzg.n(pp00Var, o210Var, (String) objO3, wceVar9, 384, 0);
            wceVar9.C();
            cp00Var3 = cp00VarN6;
        } else {
            wce wceVar10 = (wce) rk5Var;
            wceVar10.F0(-910935677);
            wceVar10.C();
            cp00Var3 = null;
        }
        boolean z4 = ((ah4Var2 == null || ah4Var2.d) && ((ah4Var = w1bVar3.a.c) == null || ah4Var.d) && z3) ? false : true;
        rp00 rp00Var4 = w1bVar3.a;
        float[] fArr = j05.a;
        wce wceVar11 = (wce) rk5Var;
        wceVar11.F0(-910130296);
        wceVar11.C();
        rp00 rp00Var5 = w1bVar3.a;
        o210 o210Var3 = szr.e;
        boolean z5 = (rp00Var3.a == null && rp00Var5.a == null) ? false : true;
        boolean z6 = (rp00Var3.d == null && rp00Var5.d == null) ? false : true;
        if (z5) {
            wceVar11.F0(-703879421);
            Object objO4 = wceVar11.o0();
            if (objO4 == pk5Var) {
                objO4 = str.concat(" alpha");
                wceVar11.R0(objO4);
            }
            cp00VarN = hzg.n(pp00Var, o210Var3, (String) objO4, wceVar11, 384, 0);
            wceVar11.C();
        } else {
            wceVar11.F0(-703709976);
            wceVar11.C();
            cp00VarN = null;
        }
        if (z6) {
            wceVar11.F0(-703642333);
            Object objO5 = wceVar11.o0();
            if (objO5 == pk5Var) {
                objO5 = str.concat(" scale");
                wceVar11.R0(objO5);
            }
            cp00VarN2 = hzg.n(pp00Var, o210Var3, (String) objO5, wceVar11, 384, 0);
            wceVar11.C();
        } else {
            wceVar11.F0(-703472888);
            wceVar11.C();
            cp00VarN2 = null;
        }
        if (z6) {
            wceVar11.F0(-703395232);
            cp00VarN3 = hzg.n(pp00Var, a, "TransformOriginInterruptionHandling", wceVar11, 384, 0);
            pp00Var2 = pp00Var;
            wceVar3 = wceVar11;
            wceVar3.C();
        } else {
            pp00Var2 = pp00Var;
            wceVar3 = wceVar11;
            wceVar3.F0(-703222904);
            wceVar3.C();
        }
        cp00 cp00Var4 = cp00VarN3;
        boolean zJ = wceVar3.j(cp00VarN) | wceVar3.h(ipaVar3) | wceVar3.h(w1bVar3) | wceVar3.j(cp00VarN2) | wceVar3.h(pp00Var2) | wceVar3.j(cp00Var4);
        Object objO6 = wceVar3.o0();
        if (zJ || objO6 == pk5Var) {
            ipaVar2 = ipaVar3;
            w1bVar2 = w1bVar3;
            toaVar = new toa(cp00VarN, cp00VarN2, pp00Var, ipaVar2, w1bVar2, cp00Var4);
            wceVar3.R0(toaVar);
        } else {
            toaVar = objO6;
            ipaVar2 = ipaVar3;
            w1bVar2 = w1bVar3;
        }
        toa toaVar2 = (toa) toaVar;
        boolean zI = wceVar3.i(z4) | wceVar3.h(function0);
        Object objO7 = wceVar3.o0();
        if (zI || objO7 == pk5Var) {
            objO7 = new yoa(z4, function0);
            wceVar3.R0(objO7);
        }
        l7l l7lVar = l7l.b;
        return ln1.Z(l7lVar, (Function1) objO7).d(new soa(pp00Var, cp00Var2, cp00Var3, cp00Var, ipaVar2, w1bVar2, function0, toaVar2)).d(l7lVar);
    }

    public static ipa b(j210 j210Var, int i) {
        ka3 ka3Var;
        ia3 ia3Var = jy9.q;
        ia3 ia3Var2 = jy9.o;
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            Map map = hp20.a;
            u2dVarB0 = uq50.b0(400.0f, 1, new uug(4294967297L));
        }
        ia3 ia3Var3 = (i & 2) != 0 ? ia3Var : ia3Var2;
        if (Intrinsics.f(ia3Var3, ia3Var2)) {
            ka3Var = jy9.f;
        } else {
            ka3Var = Intrinsics.f(ia3Var3, ia3Var) ? jy9.h : jy9.g;
        }
        return c(ka3Var, u2dVarB0, new vxr((byte) 20), true);
    }

    public static final ipa c(ka3 ka3Var, u2d u2dVar, Function1 function1, boolean z) {
        return new ipa(new rp00((k9c) null, (miw) null, new ah4(ka3Var, u2dVar, function1, z), (ytu) null, (LinkedHashMap) null, 123));
    }

    public static ipa d() {
        Map map = hp20.a;
        return c(jy9.k, uq50.b0(400.0f, 1, new uug(4294967297L)), qa0.J, true);
    }

    public static ipa e(j210 j210Var, g4v g4vVar, int i) {
        ka3 ka3Var;
        ja3 ja3Var = jy9.n;
        ja3 ja3Var2 = jy9.l;
        byte b2 = 1;
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            Map map = hp20.a;
            u2dVarB0 = uq50.b0(400.0f, 1, new uug(4294967297L));
        }
        ja3 ja3Var3 = (i & 2) != 0 ? ja3Var : ja3Var2;
        boolean z = (i & 4) != 0;
        Function1 function1 = g4vVar;
        if ((i & 8) != 0) {
            function1 = qa0.K;
        }
        if (Intrinsics.f(ja3Var3, ja3Var2)) {
            ka3Var = jy9.d;
        } else {
            ka3Var = Intrinsics.f(ja3Var3, ja3Var) ? jy9.j : jy9.g;
        }
        return c(ka3Var, u2dVarB0, new ht3(function1, b2), z);
    }

    public static ipa f(u2d u2dVar, int i) {
        if ((i & 1) != 0) {
            u2dVar = uq50.b0(400.0f, 5, null);
        }
        return new ipa(new rp00(new k9c((i & 2) != 0 ? 0.0f : 0.2f, u2dVar), (miw) null, (ah4) null, (ytu) null, (LinkedHashMap) null, 126));
    }

    public static w1b g(u2d u2dVar, int i) {
        if ((i & 1) != 0) {
            u2dVar = uq50.b0(400.0f, 5, null);
        }
        return new w1b(new rp00(new k9c(0.0f, u2dVar), (miw) null, (ah4) null, (ytu) null, (LinkedHashMap) null, 126));
    }

    public static ipa h(j210 j210Var, int i) {
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            u2dVarB0 = uq50.b0(400.0f, 5, null);
        }
        return new ipa(new rp00((k9c) null, (miw) null, (ah4) null, new ytu((i & 2) != 0 ? 0.0f : 0.92f, fo00.b, u2dVarB0), (LinkedHashMap) null, 119));
    }

    public static w1b i(j210 j210Var, int i) {
        ka3 ka3Var;
        ia3 ia3Var = jy9.q;
        ia3 ia3Var2 = jy9.o;
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            Map map = hp20.a;
            u2dVarB0 = uq50.b0(400.0f, 1, new uug(4294967297L));
        }
        ia3 ia3Var3 = (i & 2) != 0 ? ia3Var : ia3Var2;
        if (Intrinsics.f(ia3Var3, ia3Var2)) {
            ka3Var = jy9.f;
        } else {
            ka3Var = Intrinsics.f(ia3Var3, ia3Var) ? jy9.h : jy9.g;
        }
        return j(ka3Var, u2dVarB0, new vxr((byte) 21), true);
    }

    public static final w1b j(ka3 ka3Var, u2d u2dVar, Function1 function1, boolean z) {
        return new w1b(new rp00((k9c) null, (miw) null, new ah4(ka3Var, u2dVar, function1, z), (ytu) null, (LinkedHashMap) null, 123));
    }

    public static w1b k() {
        Map map = hp20.a;
        return j(jy9.k, uq50.b0(400.0f, 1, new uug(4294967297L)), qa0.L, true);
    }

    public static w1b l(j210 j210Var, g4v g4vVar, int i) {
        ka3 ka3Var;
        ja3 ja3Var = jy9.n;
        ja3 ja3Var2 = jy9.l;
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            Map map = hp20.a;
            u2dVarB0 = uq50.b0(400.0f, 1, new uug(4294967297L));
        }
        ja3 ja3Var3 = (i & 2) != 0 ? ja3Var : ja3Var2;
        boolean z = (i & 4) != 0;
        Function1 function1 = g4vVar;
        if ((i & 8) != 0) {
            function1 = zoa.i;
        }
        if (Intrinsics.f(ja3Var3, ja3Var2)) {
            ka3Var = jy9.d;
        } else {
            ka3Var = Intrinsics.f(ja3Var3, ja3Var) ? jy9.j : jy9.g;
        }
        return j(ka3Var, u2dVarB0, new ht3(function1, (byte) 2), z);
    }

    public static final ipa m(u2d u2dVar, Function1 function1) {
        return new ipa(new rp00((k9c) null, new miw(u2dVar, new apa(function1, (byte) 0)), (ah4) null, (ytu) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ ipa n(Function1 function1) {
        Map map = hp20.a;
        return m(uq50.b0(400.0f, 1, new mug(4294967297L)), function1);
    }

    public static final ipa o(u2d u2dVar, Function1 function1) {
        return new ipa(new rp00((k9c) null, new miw(u2dVar, new apa(function1, (byte) 1)), (ah4) null, (ytu) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ ipa p(int i, Function1 function1) {
        Map map = hp20.a;
        qzw qzwVarB0 = uq50.b0(400.0f, 1, new mug(4294967297L));
        if ((i & 2) != 0) {
            function1 = zoa.j;
        }
        return o(qzwVarB0, function1);
    }

    public static final w1b q(u2d u2dVar, Function1 function1) {
        return new w1b(new rp00((k9c) null, new miw(u2dVar, new apa(function1, (byte) 2)), (ah4) null, (ytu) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ w1b r(Function1 function1) {
        Map map = hp20.a;
        return q(uq50.b0(400.0f, 1, new mug(4294967297L)), function1);
    }

    public static final w1b s(u2d u2dVar, Function1 function1) {
        return new w1b(new rp00((k9c) null, new miw(u2dVar, new apa(function1, (byte) 3)), (ah4) null, (ytu) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ w1b t(int i, Function1 function1) {
        Map map = hp20.a;
        qzw qzwVarB0 = uq50.b0(400.0f, 1, new mug(4294967297L));
        if ((i & 2) != 0) {
            function1 = zoa.k;
        }
        return s(qzwVarB0, function1);
    }

    public static final ipa u(pp00 pp00Var, ipa ipaVar, rk5 rk5Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ((wce) rk5Var).h(pp00Var)) || (i & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            objO0 = b.d(ipaVar, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        df1 df1Var = pp00Var.a;
        nqw nqwVar = (nqw) pp00Var.d;
        if (df1Var.j0() == nqwVar.getValue() && pp00Var.a.j0() == roa.Visible) {
            if (pp00Var.i()) {
                uhlVar.setValue(ipaVar);
            } else {
                uhlVar.setValue(ipa.b);
            }
        } else if (nqwVar.getValue() == roa.Visible) {
            uhlVar.setValue(((ipa) uhlVar.getValue()).a(ipaVar));
        }
        return (ipa) uhlVar.getValue();
    }

    public static final w1b v(pp00 pp00Var, w1b w1bVar, rk5 rk5Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ((wce) rk5Var).h(pp00Var)) || (i & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            objO0 = b.d(w1bVar, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        df1 df1Var = pp00Var.a;
        nqw nqwVar = (nqw) pp00Var.d;
        if (df1Var.j0() == nqwVar.getValue() && pp00Var.a.j0() == roa.Visible) {
            if (pp00Var.i()) {
                uhlVar.setValue(w1bVar);
            } else {
                uhlVar.setValue(w1b.b);
            }
        } else if (nqwVar.getValue() != roa.Visible) {
            uhlVar.setValue(((w1b) uhlVar.getValue()).a(w1bVar));
        }
        return (w1b) uhlVar.getValue();
    }
}
