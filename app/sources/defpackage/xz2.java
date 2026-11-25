package defpackage;

import androidx.compose.runtime.b;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xz2 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ c0n d;
    public final /* synthetic */ h03 e;
    public final /* synthetic */ yz2 f;

    public /* synthetic */ xz2(boolean z, h03 h03Var, c0n c0nVar, yz2 yz2Var) {
        this.c = z;
        this.e = h03Var;
        this.d = c0nVar;
        this.f = yz2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jD;
        String strA;
        bx8 bx8Var;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.d(Boolean.FALSE, vlf.t);
                        wceVar.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarK = a930.k(phw.v(phw.e(l7lVar, 1.0f), 3), 0.8f);
                    boolean z = this.c;
                    h03 h03Var = this.e;
                    if (z) {
                        wceVar.F0(-992501024);
                        if (Intrinsics.f(h03Var, g03.a)) {
                            wceVar.F0(106534190);
                            mx8 mx8Var = zfx.a;
                            jD = uz8.d.d(wceVar);
                            wceVar.w(false);
                        } else if (Intrinsics.f(h03Var, f03.a)) {
                            wceVar.F0(106537422);
                            mx8 mx8Var2 = zfx.a;
                            jD = u29.d.d(wceVar);
                            wceVar.w(false);
                        } else {
                            if (!Intrinsics.f(h03Var, e03.a)) {
                                throw yjx.p(wceVar, 106531170, false);
                            }
                            wceVar.F0(106540878);
                            mx8 mx8Var3 = zfx.a;
                            jD = s19.d.d(wceVar);
                            wceVar.w(false);
                        }
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-992641826);
                        mx8 mx8Var4 = zfx.a;
                        jD = ey8.d.d(wceVar);
                        wceVar.w(false);
                    }
                    o7l o7lVarN = yg8.n(o7lVarK, jD, pwt.b(8.0f));
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new k9(uhlVar, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarG0 = ut3.G0(androidx.compose.foundation.b.c(o7lVarN, false, null, null, (Function0) objO1, 15), 16.0f, 8.0f);
                    x05 x05VarA = v05.a(new j42(4.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
                    wceVar.F0(2085332364);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
                    if (z) {
                        strA = tos.a.b(h03Var.getClass()).A();
                    } else {
                        strA = "Monitor Disabled";
                    }
                    vlfVar.J(new apy(rr4.l("Bandwidth State: ", strA)), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
                    ofj ofjVar = ofj.p;
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        zfx.a.getClass();
                        mx8 mx8Var5 = mx8.a;
                        bx8Var = bx8.B;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var6 = mx8.a;
                        bx8Var = bx8.u;
                    }
                    wce wceVar2 = wceVar;
                    ofjVar.o(bx8Var, ((Boolean) uhlVar.getValue()).booleanValue() ? "Collapse" : "Expand", null, null, null, wceVar2, 0, 28);
                    wceVar2.w(true);
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar2.F0(1314219685);
                        c0n c0nVar = this.d;
                        apy apyVar = new apy(fbu.f((int) c0nVar.a, "Min bytes for sample: "));
                        uiy uiyVar = uiy.Size50;
                        vlfVar.I(apyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                        int iA = gmk.a(c0nVar.f);
                        int iA2 = gmk.a(c0nVar.g);
                        int iA3 = gmk.a(c0nVar.h);
                        int iA4 = gmk.a(c0nVar.i);
                        StringBuilder sbS = d6e.s(iA, iA2, "Low: ", "/", " | Moderate: ");
                        sbS.append(iA3);
                        sbS.append("/");
                        sbS.append(iA4);
                        vlfVar.I(new apy(sbS.toString()), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                        vlfVar.I(new apy("New sample weight: " + String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c0nVar.b)}, 1)) + " | Ramp up sample count: " + c0nVar.c), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                        vlfVar.I(new apy("Min samples before change: " + c0nVar.d + " | Min bandwidth to sample: " + c0nVar.e), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                        wce wceVar3 = wceVar2;
                        Unit unit = Unit.a;
                        wceVar3.w(false);
                        yz2 yz2Var = this.f;
                        Double d = yz2Var.a;
                        if (d == null) {
                            wceVar3.F0(2087487947);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(2087487948);
                            vlfVar.I(new apy("Bandwidth Monitor Average Kbps: " + d.doubleValue()), null, null, null, uiyVar, 0, 0, null, null, null, wceVar3, 24576, 0, 1006);
                            wceVar3 = wceVar3;
                            wceVar3.w(false);
                        }
                        List list = yz2Var.e;
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            wceVar3.F0(2087777270);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(2087777271);
                            wce wceVar4 = wceVar3;
                            vlfVar.I(new apy("Last 5 Samples Kbps: " + list), null, null, null, uiyVar, 0, 0, null, null, null, wceVar4, 24576, 0, 1006);
                            wceVar3 = wceVar4;
                            wceVar3.w(false);
                        }
                        wce wceVar5 = wceVar3;
                        vlfVar.I(new apy(fbu.f(yz2Var.b, "Bandwidth Monitor Sample Count: ")), null, null, null, uiyVar, 0, 0, null, null, null, wceVar5, 24576, 0, 1006);
                        vlfVar.I(new apy(fbu.f(yz2Var.c, "Bandwidth Monitor Failure Count: ")), null, null, null, uiyVar, 0, 0, null, null, null, wceVar5, 24576, 0, 1006);
                        wceVar2 = wceVar5;
                    }
                    wceVar2.w(false);
                    wceVar2.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                u84.c(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ xz2(boolean z, c0n c0nVar, h03 h03Var, yz2 yz2Var, int i) {
        this.c = z;
        this.d = c0nVar;
        this.e = h03Var;
        this.f = yz2Var;
    }
}
