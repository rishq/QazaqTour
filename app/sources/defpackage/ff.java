package defpackage;

import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ff implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ff(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.i = obj7;
        this.j = obj8;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        nf5 nf5Var;
        w5x w5xVar;
        boolean z2;
        nf5 nf5Var2;
        int i;
        String str;
        boolean zI;
        Object objO0;
        byte b = this.b;
        o7l o7lVarC = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 1;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        Object obj9 = this.d;
        Object obj10 = this.c;
        switch (b) {
            case 0:
                of ofVar = (of) obj10;
                og ogVar = (og) obj9;
                ef efVar = (ef) obj8;
                ah ahVar = (ah) obj7;
                ef efVar2 = (ef) obj6;
                ef efVar3 = (ef) obj5;
                ef efVar4 = (ef) obj4;
                ef efVar5 = (ef) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rwm.a(ogVar.n, szr.K(1804342331, wceVar, new gf(ofVar, efVar, ahVar, efVar2, efVar3, efVar4, efVar5, ut3.d0(ofVar.s, wceVar, 0), ut3.d0(ofVar.r, wceVar, 0), (byte) 0)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                tfg tfgVar = (tfg) obj10;
                i75 i75Var = (i75) obj9;
                c55 c55Var = (c55) obj8;
                Map map = (Map) obj7;
                jm jmVar = (jm) obj6;
                cl clVar = (cl) obj5;
                uhl uhlVar = (uhl) obj4;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    al alVar = ((im) uhlVar.getValue()).b;
                    boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
                    uhl uhlVarU = hvo.u(i75Var.k, wceVar2, 0);
                    uhl uhlVarU2 = hvo.u(i75Var.p, wceVar2, 0);
                    uhl uhlVarU3 = hvo.u(i75Var.v, wceVar2, 0);
                    uhl uhlVarU4 = hvo.u(i75Var.u, wceVar2, 0);
                    uhl uhlVarU5 = hvo.u(i75Var.n, wceVar2, 0);
                    uhl uhlVarU6 = hvo.u(i75Var.o, wceVar2, 0);
                    j62.a(tfgVar, alVar, new jl(((j75) uhlVarU.getValue()).a, (ncr) uhlVarU2.getValue(), ((Boolean) uhlVarU3.getValue()).booleanValue(), ((Boolean) uhlVarU4.getValue()).booleanValue(), zBooleanValue || ((u1o) uhlVarU6.getValue()).c, ((u1o) uhlVarU6.getValue()).b, (i1r) uhlVarU5.getValue()), c55Var.e, map, jmVar.i, clVar, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                j62.a((tfg) obj10, (al) obj9, (jl) obj8, (j4y) obj7, (Map) obj6, (ycd) obj5, (cl) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                Function0 function0 = (Function0) obj10;
                zg4 zg4Var = (zg4) obj9;
                iom iomVar = (iom) obj8;
                Function1 function1 = (Function1) obj7;
                Function2 function2 = (Function2) obj6;
                Function1 function3 = (Function1) obj5;
                Function1 function4 = (Function1) obj4;
                Function0 function5 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    o7l o7lVarS = vbh.S(o7lVarC, new if4(b2));
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    oy2.u(function0, wceVar3, 0);
                    if (Intrinsics.f(zg4Var, yg4.a)) {
                        wceVar3.F0(-1447276218);
                        wceVar3.w(false);
                    } else {
                        if (!(zg4Var instanceof xg4)) {
                            throw yjx.p(wceVar3, -1447277404, false);
                        }
                        wceVar3.F0(-1915808793);
                        uvh uvhVar = new uvh(1.0f, false);
                        boolean zH = wceVar3.h(zg4Var) | wceVar3.h(iomVar) | wceVar3.h(function1) | wceVar3.h(function2) | wceVar3.h(function3) | wceVar3.h(function4);
                        Object objO1 = wceVar3.o0();
                        if (zH || objO1 == pk5Var) {
                            objO1 = new nw1(zg4Var, iomVar, function1, function2, function3, function4, (byte) 4);
                            wceVar3.R0(objO1);
                        }
                        p45.d(uvhVar, null, null, null, null, null, false, null, (Function1) objO1, wceVar3, 0, 510);
                        if (((xg4) zg4Var).c) {
                            z = false;
                            oy2.i(yjx.h(-1915262542, R.string.navigator_switch_route_clear_route, wceVar3), function5, wceVar3, 0);
                            wceVar3.w(false);
                        } else {
                            z = false;
                            wceVar3.F0(-1915033824);
                            wceVar3.w(false);
                        }
                        wceVar3.w(z);
                    }
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                uad uadVar = (uad) obj10;
                Function0 function6 = (Function0) obj9;
                uhl uhlVar3 = (uhl) obj8;
                tki tkiVar = (tki) obj7;
                zgz zgzVar = (zgz) obj6;
                i60 i60Var = (i60) obj5;
                w5x w5xVar2 = (w5x) obj4;
                w5x w5xVar3 = (w5x) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarY = o41.Y(o41.Z(ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13)));
                    guj gujVar = ((mek) uhlVar3.getValue()).b;
                    boolean z3 = ((mek) uhlVar3.getValue()).e.e;
                    boolean zJ = wceVar4.j(uadVar);
                    Object objO2 = wceVar4.o0();
                    if (zJ || objO2 == pk5Var) {
                        objO2 = new yx6(uadVar, (byte) 4);
                        wceVar4.R0(objO2);
                    }
                    Function0 function7 = (Function0) objO2;
                    boolean zJ2 = wceVar4.j(uadVar);
                    Object objO3 = wceVar4.o0();
                    if (zJ2 || objO3 == pk5Var) {
                        objO3 = new yx6(uadVar, (byte) 5);
                        wceVar4.R0(objO3);
                    }
                    Function0 function8 = (Function0) objO3;
                    boolean zJ3 = wceVar4.j(uadVar);
                    Object objO4 = wceVar4.o0();
                    if (zJ3 || objO4 == pk5Var) {
                        objO4 = new yx6(uadVar, (byte) 6);
                        wceVar4.R0(objO4);
                    }
                    Function0 function9 = (Function0) objO4;
                    boolean zJ4 = wceVar4.j(uadVar);
                    Object objO5 = wceVar4.o0();
                    if (zJ4 || objO5 == pk5Var) {
                        objO5 = new yx6(uadVar, (byte) 7);
                        wceVar4.R0(objO5);
                    }
                    Function0 function10 = (Function0) objO5;
                    boolean zJ5 = wceVar4.j(uadVar);
                    Object objO6 = wceVar4.o0();
                    if (zJ5 || objO6 == pk5Var) {
                        objO6 = new yx6(uadVar, (byte) 8);
                        wceVar4.R0(objO6);
                    }
                    cvt.l(gujVar, o7lVarY, z3, function7, function8, function9, function10, function6, (Function0) objO6, szr.K(-1396185106, wceVar4, new mb((Object) tkiVar, (Object) zgzVar, (Object) i60Var, (Object) w5xVar2, (Object) w5xVar3, (byte) 28)), wceVar4, 805306368, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                List list = (List) obj10;
                ejo ejoVar = (ejo) obj9;
                Function1 function11 = (Function1) obj8;
                uad uadVar2 = (uad) obj7;
                Function0 function12 = (Function0) obj6;
                Function0 function13 = (Function0) obj5;
                Function0 function14 = (Function0) obj4;
                Function0 function15 = (Function0) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    if (list != null) {
                        wceVar5.F0(595803389);
                        baj.m(list, iaj.m0(ejoVar, function11, uadVar2), wceVar5, 0);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(596058457);
                        List listM0 = CollectionsKt.M0(ejoVar.a);
                        t7k t7kVar = ejoVar.e;
                        String str2 = ejoVar.d;
                        mac macVar = ejoVar.g;
                        cmf cmfVar = ejoVar.h;
                        boolean z4 = ejoVar.b;
                        ofy ofyVar = ejoVar.c;
                        tfg tfgVar2 = ejoVar.f;
                        boolean zJ6 = wceVar5.j(uadVar2);
                        Object objO7 = wceVar5.o0();
                        if (zJ6 || objO7 == pk5Var) {
                            objO7 = new ihb(uadVar2, (byte) 2);
                            wceVar5.R0(objO7);
                        }
                        tsi.j(listM0, t7kVar, str2, z4, ofyVar, tfgVar2, function11, (Function2) objO7, macVar, cmfVar, wceVar5, 0, 8, 64);
                        wceVar5.w(false);
                    }
                    s7j.q(((puq) function12.invoke()).a, ((puq) function12.invoke()).c, nsh.Default.getId(), false, null, null, wceVar5, 3072, 48);
                    s7j.q(((puq) function13.invoke()).a, ((puq) function13.invoke()).c, psh.Default.getId(), false, null, null, wceVar5, 3072, 48);
                    if (((zel) function14.invoke()).c) {
                        wceVar5.F0(597626871);
                        f9j.d(((zel) function14.invoke()).a, null, false, ((puq) function15.invoke()).d, null, wceVar5, 0, 22);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(597915698);
                        s7j.q(((puq) function15.invoke()).a, ((puq) function15.invoke()).c, null, false, ((puq) function15.invoke()).d, null, wceVar5, 0, 44);
                        wceVar5.w(false);
                    }
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                qri.j((List) obj10, (Set) obj9, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                gfj.t((dol) obj10, (Function0) obj9, (List) obj8, (Function0) obj7, (Function1) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                iaj.B((ReviewFlowConfig) obj10, (aqu) obj9, (Function0) obj8, (Function0) obj7, (nrt) obj6, (myr) obj5, (hb30) obj4, (a8q) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                tfg tfgVar3 = (tfg) obj10;
                hai haiVar = (hai) obj9;
                zb30 zb30Var = (zb30) obj8;
                udt udtVar = (udt) obj7;
                tfg tfgVar4 = (tfg) obj6;
                tfg tfgVar5 = (tfg) obj5;
                y3e y3eVar = (y3e) obj4;
                fbi fbiVar = (fbi) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    e3o.i.C(tfgVar3, haiVar, null, zb30Var, udtVar, tfgVar4, tfgVar5, y3eVar, fbiVar, wceVar6, 805306368, 4);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((s2l) obj10).u((xje) obj9, (String) obj8, (b5c) obj7, (mad) obj6, (s7g) obj5, (b5c) obj4, (Function1) obj3, (rk5) obj, p45.i0(24625));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                s7j.x((String) obj10, (qa5) obj9, (Function0) obj8, (Function0) obj7, (z7j) obj6, (zi00) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(32769));
                return Unit.a;
            default:
                b220 b220Var = (b220) obj10;
                b120 b120Var = (b120) obj9;
                String str3 = (String) obj8;
                String str4 = (String) obj7;
                String str5 = (String) obj6;
                Function1 function16 = (Function1) obj5;
                kif kifVar = (kif) obj4;
                w5x w5xVar4 = (w5x) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    nf5 nf5Var3 = b220Var != null ? b220Var.f : null;
                    boolean z5 = nf5Var3 instanceof lf5;
                    if (b220Var != null) {
                        w5xVar = w5xVar4;
                        long j = b220Var.d.a;
                        if (b120Var == null) {
                            nf5Var = nf5Var3;
                        } else {
                            nf5Var = nf5Var3;
                            if (j == b120Var.a) {
                                z2 = true;
                            }
                            o7l o7lVarK = a930.k(o7lVarC, ((Number) w5xVar.getValue()).floatValue());
                            if (b220Var != null) {
                                wceVar7.F0(-1258921031);
                                bx9 bx9Var = lvg.a;
                                q4l q4lVar = q4l.c;
                                nf5Var2 = nf5Var;
                                if (nf5Var2 instanceof kf5) {
                                    str = str3;
                                } else if (z5) {
                                    str = str4;
                                } else {
                                    str = str5;
                                }
                                put putVar = new put(0);
                                zI = wceVar7.i(z5) | wceVar7.j(kifVar) | wceVar7.h(function16) | wceVar7.j(b220Var);
                                objO0 = wceVar7.o0();
                                if (zI || objO0 == pk5Var) {
                                    ke7 ke7Var = new ke7((byte) 4, function16, kifVar, b220Var, z5);
                                    wceVar7.R0(ke7Var);
                                    objO0 = ke7Var;
                                }
                                o7lVarC = b.c(q4lVar, false, str, putVar, (Function0) objO0, 9);
                                i = 0;
                                wceVar7.w(false);
                            } else {
                                nf5Var2 = nf5Var;
                                i = 0;
                                wceVar7.F0(-1257984769);
                                wceVar7.w(false);
                            }
                            bjz.a(nf5Var2, o7lVarK.d(o7lVarC), z2, wceVar7, i);
                        }
                    } else {
                        nf5Var = nf5Var3;
                        w5xVar = w5xVar4;
                    }
                    z2 = false;
                    o7l o7lVarK2 = a930.k(o7lVarC, ((Number) w5xVar.getValue()).floatValue());
                    if (b220Var != null) {
                        wceVar7.F0(-1258921031);
                        bx9 bx9Var2 = lvg.a;
                        q4l q4lVar2 = q4l.c;
                        nf5Var2 = nf5Var;
                        if (nf5Var2 instanceof kf5) {
                            str = str3;
                        } else if (z5) {
                            str = str4;
                        } else {
                            str = str5;
                        }
                        put putVar2 = new put(0);
                        zI = wceVar7.i(z5) | wceVar7.j(kifVar) | wceVar7.h(function16) | wceVar7.j(b220Var);
                        objO0 = wceVar7.o0();
                        if (zI) {
                            ke7 ke7Var2 = new ke7((byte) 4, function16, kifVar, b220Var, z5);
                            wceVar7.R0(ke7Var2);
                            objO0 = ke7Var2;
                        } else {
                            ke7 ke7Var3 = new ke7((byte) 4, function16, kifVar, b220Var, z5);
                            wceVar7.R0(ke7Var3);
                            objO0 = ke7Var3;
                        }
                        o7lVarC = b.c(q4lVar2, false, str, putVar2, (Function0) objO0, 9);
                        i = 0;
                        wceVar7.w(false);
                    } else {
                        nf5Var2 = nf5Var;
                        i = 0;
                        wceVar7.F0(-1257984769);
                        wceVar7.w(false);
                    }
                    bjz.a(nf5Var2, o7lVarK2.d(o7lVarC), z2, wceVar7, i);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ff(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.i = obj7;
        this.j = obj8;
    }
}
