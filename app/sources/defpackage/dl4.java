package defpackage;

import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dl4 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ dl4(Integer num, Integer num2, Integer num3, xx8 xx8Var, Function0 function0, Function0 function1) {
        this.b = (byte) 10;
        py8 py8Var = py8.d;
        this.d = num;
        this.e = num2;
        this.f = num3;
        this.g = xx8Var;
        this.c = function0;
        this.h = function1;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x035a  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:108:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:111:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:115:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:118:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:121:0x0401 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0403  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:93:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [cpy] */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v4, types: [rk5, wce] */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        l7l l7lVar;
        cpy cpyVar;
        int i;
        ?? r7;
        boolean z;
        l7l l7lVar2;
        o7l o7lVarJ0;
        wa1 wa1Var;
        boolean z2;
        o7l o7lVarA;
        o7l o7lVarJ1;
        int i2;
        qw4 qw4Var;
        ?? P;
        Double dValueOf;
        double dLatitude;
        Point point;
        vie vieVar;
        Double dValueOf2;
        double dLongitude;
        boolean zH;
        Object objO0;
        float f;
        boolean zH2;
        Object objO1;
        Object objO2;
        Object objO3;
        boolean zJ;
        Object objO4;
        byte b = this.b;
        l7l l7lVar3 = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 16;
        Object obj4 = this.e;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.c;
        Object obj9 = this.d;
        switch (b) {
            case 0:
                u8g u8gVar = (u8g) obj9;
                cpy cpyVar2 = (cpy) obj7;
                u8g u8gVar2 = (u8g) obj4;
                cpy cpyVar3 = (cpy) obj6;
                il4 il4Var = (il4) obj5;
                Function0 function0 = (Function0) obj8;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ka3 ka3Var = jy9.c;
                ((ek3) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    l7l l7lVar4 = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, l7lVar4);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var2 = ik5.g;
                    h7z.f(wceVar, iduVarA, wa1Var2);
                    wa1 wa1Var3 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var4 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var4);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var5 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var5);
                    t8g t8gVar = t8g.a;
                    if (Intrinsics.f(u8gVar, t8gVar)) {
                        l7lVar = l7lVar4;
                        cpyVar = cpyVar3;
                        wceVar.F0(1860111027);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1859717978);
                        if (cpyVar2 != null) {
                            zfx.b.getClass();
                            o7lVarJ1 = ut3.J0(l7lVar4, 0.0f, 0.0f, y29.A, 0.0f, 11);
                            l7lVar = l7lVar4;
                        } else {
                            l7lVar = l7lVar4;
                            o7lVarJ1 = l7lVar;
                        }
                        o7l o7lVarN = phw.n(o7lVarJ1, !(u8gVar instanceof s8g) ? 32.0f : 24.0f);
                        mok mokVarC = rj3.c(ka3Var, false);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                        wceVar.J0();
                        cpyVar = cpyVar3;
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC, wa1Var2);
                        h7z.f(wceVar, q2qVarP2, wa1Var3);
                        u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF2, wa1Var5);
                        yg8.e(u8gVar, null, wceVar, 0, 2);
                        wceVar.w(true);
                        wceVar.w(false);
                    }
                    if (cpyVar2 != null) {
                        wceVar.F0(1860148599);
                        vlf.u.J(cpyVar2, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
                        wce wceVar2 = wceVar;
                        i = 0;
                        wceVar2.w(false);
                        r7 = wceVar2;
                    } else {
                        wce wceVar3 = wceVar;
                        i = 0;
                        wceVar3.F0(1860329267);
                        wceVar3.w(false);
                        r7 = wceVar3;
                    }
                    if (Intrinsics.f(u8gVar2, t8gVar)) {
                        z = true;
                        r7.F0(1861641683);
                        r7.w(i);
                    } else {
                        r7.F0(1860424096);
                        String strC = cpyVar.c(r7, i);
                        if (cpyVar2 != null) {
                            zfx.b.getClass();
                            l7lVar2 = l7lVar;
                            o7lVarJ0 = ut3.J0(l7lVar2, y29.A, 0.0f, 0.0f, 0.0f, 14);
                        } else {
                            l7lVar2 = l7lVar;
                            o7lVarJ0 = l7lVar2;
                        }
                        o7l o7lVarN2 = phw.n(o7lVarJ0, u8gVar2 instanceof s8g ? 16.0f : 32.0f);
                        if (il4Var == il4.EndIcon) {
                            z2 = false;
                            wa1Var = wa1Var5;
                            o7lVarA = b.a(l7lVar2, null, null, true, strC, new put(0), function0);
                        } else {
                            wa1Var = wa1Var5;
                            z2 = false;
                            o7lVarA = l7lVar2;
                        }
                        o7l o7lVarD = o7lVarN2.d(o7lVarA);
                        mok mokVarC2 = rj3.c(ka3Var, z2);
                        int iHashCode3 = Long.hashCode(r7.T);
                        q2q q2qVarP3 = r7.p();
                        o7l o7lVarF3 = e78.F(r7, o7lVarD);
                        r7.J0();
                        if (r7.S) {
                            r7.o(vuhVar);
                        } else {
                            r7.U0();
                        }
                        h7z.f(r7, mokVarC2, wa1Var2);
                        h7z.f(r7, q2qVarP3, wa1Var3);
                        u.A(iHashCode3, r7, wa1Var4, r7, qa0Var);
                        h7z.f(r7, o7lVarF3, wa1Var);
                        yg8.e(u8gVar2, m8g.Small, r7, 48, 0);
                        z = true;
                        r7.w(true);
                        r7.w(false);
                    }
                    r7.w(z);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                uw4 uw4Var = (uw4) obj9;
                Function1 function1 = (Function1) obj4;
                Function1 function2 = (Function1) obj7;
                Function0 function3 = (Function0) obj8;
                Function1 function4 = (Function1) obj6;
                Function1 function5 = (Function1) obj5;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar4 = (wce) rk5Var2;
                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    tw4 tw4Var = uw4Var instanceof tw4 ? (tw4) uw4Var : null;
                    if (tw4Var == null) {
                        wceVar4.F0(35281420);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(35281421);
                        int i3 = sw4.a[tw4Var.b.ordinal()];
                        if (i3 == 1) {
                            i2 = R.string.collaborators_drawer_title;
                        } else {
                            if (i3 != 2) {
                                k530.a();
                                return null;
                            }
                            i2 = R.string.collaborators_drawer_title_transfer_ownership;
                        }
                        wx4.g(uq50.d0(wceVar4, i2), tw4Var.b, function1, function2, function3, function4, function5, tw4Var.a, wceVar4, 0);
                        wceVar4.w(false);
                    }
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 2:
                final qw4 qw4Var2 = (qw4) obj9;
                final Function1 function6 = (Function1) obj4;
                final Function1 function7 = (Function1) obj7;
                pw4 pw4Var = (pw4) obj6;
                Function1 function8 = (Function1) obj5;
                Function1 function9 = (Function1) obj8;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var3;
                if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    boolean zH3 = wceVar5.h(function6) | wceVar5.h(qw4Var2);
                    Object objO5 = wceVar5.o0();
                    if (zH3 || objO5 == pk5Var) {
                        final byte b3 = 0;
                        objO5 = new Function0() { // from class: sx4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                qw4 qw4Var3 = qw4Var2;
                                Function1 function10 = function6;
                                switch (b4) {
                                    case 0:
                                        function10.invoke(new h0t(qw4Var3.a.d));
                                        break;
                                    default:
                                        function10.invoke(new h0t(qw4Var3.a.d));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar5.R0(objO5);
                    }
                    Function0 function10 = (Function0) objO5;
                    boolean zH4 = wceVar5.h(function7) | wceVar5.h(qw4Var2);
                    Object objO6 = wceVar5.o0();
                    if (zH4 || objO6 == pk5Var) {
                        final byte b4 = 1;
                        objO6 = new Function0() { // from class: sx4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                qw4 qw4Var3 = qw4Var2;
                                Function1 function11 = function7;
                                switch (b5) {
                                    case 0:
                                        function11.invoke(new h0t(qw4Var3.a.d));
                                        break;
                                    default:
                                        function11.invoke(new h0t(qw4Var3.a.d));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar5.R0(objO6);
                    }
                    Function0 function11 = (Function0) objO6;
                    boolean zF = wceVar5.f(pw4Var.ordinal()) | wceVar5.h(function8) | wceVar5.h(qw4Var2) | wceVar5.h(function9);
                    Object objO7 = wceVar5.o0();
                    if (zF || objO7 == pk5Var) {
                        qw4Var = qw4Var2;
                        f32 f32Var = new f32(pw4Var, function8, qw4Var, function9, (byte) 3);
                        wceVar5.R0(f32Var);
                        objO7 = f32Var;
                    } else {
                        qw4Var = qw4Var2;
                    }
                    wx4.d(qw4Var, function10, function11, (Function0) objO7, pw4Var, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 3:
                Function0 function12 = (Function0) obj8;
                Function0 function13 = (Function0) obj9;
                Function0 function14 = (Function0) obj4;
                Function0 function15 = (Function0) obj7;
                Function0 function16 = (Function0) obj6;
                bpy bpyVar = (bpy) obj5;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar6 = (wce) rk5Var4;
                if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zH5 = wceVar6.h(function12) | wceVar6.h(function13);
                    Object objO8 = wceVar6.o0();
                    if (zH5 || objO8 == pk5Var) {
                        objO8 = new z87(function12, function13, (byte) 3);
                        wceVar6.R0(objO8);
                    }
                    k71.b((Function0) objO8, null, false, null, null, szr.K(1911000637, wceVar6, new uu1(bpyVar, (byte) 12)), wceVar6, 196608, 30);
                    boolean zH6 = wceVar6.h(function12) | wceVar6.h(function14);
                    Object objO9 = wceVar6.o0();
                    if (zH6 || objO9 == pk5Var) {
                        objO9 = new z87(function12, function14, (byte) 0);
                        wceVar6.R0(objO9);
                    }
                    k71.b((Function0) objO9, null, false, null, null, hj30.a, wceVar6, 196608, 30);
                    boolean zH7 = wceVar6.h(function12) | wceVar6.h(function15);
                    Object objO10 = wceVar6.o0();
                    if (zH7 || objO10 == pk5Var) {
                        objO10 = new z87(function12, function15, (byte) 1);
                        wceVar6.R0(objO10);
                    }
                    k71.b((Function0) objO10, null, false, null, null, hj30.b, wceVar6, 196608, 30);
                    boolean zH8 = wceVar6.h(function12) | wceVar6.h(function16);
                    Object objO11 = wceVar6.o0();
                    if (zH8 || objO11 == pk5Var) {
                        objO11 = new z87(function12, function16, (byte) 2);
                        wceVar6.R0(objO11);
                    }
                    k71.b((Function0) objO11, null, false, null, null, hj30.c, wceVar6, 196608, 30);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 4:
                w5x w5xVar = (w5x) obj9;
                Function1 function17 = (Function1) obj4;
                Function1 function18 = (Function1) obj7;
                Function0 function19 = (Function0) obj8;
                Function1 function20 = (Function1) obj6;
                Function1 function21 = (Function1) obj5;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                boolean z3 = (iIntValue5 & 17) != 16;
                int i4 = iIntValue5 & 1;
                wce wceVar7 = (wce) rk5Var5;
                if (wceVar7.t0(i4, z3)) {
                    nn1.h(w5xVar, function17, function18, function19, function20, function21, phw.e(l7lVar3, 1.0f), wceVar7, 1572864);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 5:
                Set set = (Set) obj9;
                Set set2 = (Set) obj7;
                uhl uhlVar = (uhl) obj6;
                List list = (List) obj5;
                nnl nnlVar = (nnl) obj8;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                wce wceVar8 = (wce) rk5Var6;
                if (wceVar8.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    boolean zJ2 = wceVar8.j(set);
                    Object obj10 = this.e;
                    boolean zJ3 = wceVar8.j(obj10) | zJ2 | wceVar8.j(set2) | wceVar8.h(uhlVar);
                    Object objO12 = wceVar8.o0();
                    if (zJ3 || objO12 == pk5Var) {
                        objO12 = new ai((Object) set, obj10, (Object) set2, (Object) uhlVar, (byte) 11);
                        wceVar8.R0(objO12);
                    }
                    isg.f(obj10, (Function1) objO12, wceVar8);
                    wceVar8.F0(358947325);
                    if (list instanceof RandomAccess) {
                        ohl ohlVar = new ohl(list.size());
                        P = new ArrayList(list.size());
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Object obj11 = list.get(i5);
                            if (ohlVar.a(obj11)) {
                                P.add(obj11);
                            }
                        }
                    } else {
                        P = CollectionsKt.P(list);
                    }
                    if (!P.isEmpty()) {
                        ListIterator listIterator = P.listIterator(P.size());
                        while (listIterator.hasPrevious()) {
                            nnlVar = new nnl(nnlVar, szr.K(-330823412, wceVar8, new vr((onl) listIterator.previous(), nnlVar, b2)));
                        }
                    }
                    wceVar8.w(false);
                    nnlVar.a(wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 6:
                l4b l4bVar = (l4b) obj9;
                Function1 function22 = (Function1) obj4;
                Function1 function23 = (Function1) obj7;
                Function0 function24 = (Function0) obj8;
                Function1 function25 = (Function1) obj6;
                Function1 function26 = (Function1) obj5;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar9 = (wce) rk5Var7;
                if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    p510.t(l4bVar.a, wceVar9, 0);
                    p510.c(l4bVar.b, l4bVar.c, wceVar9, 0);
                    p510.K(l4bVar.d, function22, function23, function24, function25, function26, wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 7:
                j8z j8zVar = (j8z) obj9;
                pp00 pp00Var = (pp00) obj4;
                Boolean bool = (Boolean) obj7;
                Function1 function27 = (Function1) obj6;
                Function1 function28 = (Function1) obj5;
                Function1 function29 = (Function1) obj8;
                od1 od1Var = (od1) obj;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                od1Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((wce) rk5Var8).h(od1Var) : ((wce) rk5Var8).j(od1Var) ? 4 : 2;
                }
                wce wceVar10 = (wce) rk5Var8;
                if (!wceVar10.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    wceVar10.w0();
                } else if (j8zVar instanceof i8z) {
                    wceVar10.F0(930825881);
                    c5q.i((i8z) j8zVar, (od1Var.a().h() || pp00Var.h()) ? false : true, bool, function27, function28, function29, ut3.H0(ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), 8.0f, 0.0f, 2), wceVar10, 0);
                    wceVar10.w(false);
                } else if (j8zVar instanceof e8z) {
                    wceVar10.F0(930846423);
                    p9q.f(null, wceVar10, 0);
                    wceVar10.w(false);
                } else {
                    if (!(j8zVar instanceof d8z) && !(j8zVar instanceof f8z)) {
                        throw yjx.p(wceVar10, 930823586, false);
                    }
                    wceVar10.F0(930851007);
                    wceVar10.w(false);
                }
                return Unit.a;
            case 8:
                mek mekVar = (mek) obj9;
                xfy xfyVar = (xfy) obj4;
                w5x w5xVar2 = (w5x) obj7;
                Function1 function30 = (Function1) obj6;
                uhl uhlVar2 = (uhl) obj5;
                fqw fqwVar = (fqw) obj8;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar11 = (wce) rk5Var9;
                if (wceVar11.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    ofj ofjVar = al6.h;
                    l7l l7lVar5 = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar5, 1.0f);
                    idu iduVarA2 = hdu.a(ofjVar, jy9.l, wceVar11, 6);
                    int iHashCode4 = Long.hashCode(wceVar11.T);
                    q2q q2qVarP4 = wceVar11.p();
                    o7l o7lVarF4 = e78.F(wceVar11, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar2);
                    } else {
                        wceVar11.U0();
                    }
                    wa1 wa1Var6 = ik5.g;
                    h7z.f(wceVar11, iduVarA2, wa1Var6);
                    wa1 wa1Var7 = ik5.f;
                    h7z.f(wceVar11, q2qVarP4, wa1Var7);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    wa1 wa1Var8 = ik5.j;
                    h7z.b(wceVar11, numValueOf2, wa1Var8);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar11, qa0Var2);
                    wa1 wa1Var9 = ik5.d;
                    h7z.f(wceVar11, o7lVarF4, wa1Var9);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar11, 0);
                    int iHashCode5 = Long.hashCode(wceVar11.T);
                    q2q q2qVarP5 = wceVar11.p();
                    o7l o7lVarF5 = e78.F(wceVar11, l7lVar5);
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar2);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, x05VarA, wa1Var6);
                    h7z.f(wceVar11, q2qVarP5, wa1Var7);
                    u.A(iHashCode5, wceVar11, wa1Var8, wceVar11, qa0Var2);
                    h7z.f(wceVar11, o7lVarF5, wa1Var9);
                    vlf vlfVar = vlf.u;
                    vlfVar.J(new apy(HttpHeaders.Names.LOCATION), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 1022);
                    Point point2 = (Point) uhlVar2.getValue();
                    if (point2 != null) {
                        dLatitude = point2.latitude();
                    } else {
                        vie vieVar2 = (vie) w5xVar2.getValue();
                        if (vieVar2 != null) {
                            dLatitude = vieVar2.b;
                        } else {
                            dValueOf = null;
                        }
                        point = (Point) uhlVar2.getValue();
                        if (point != null) {
                            dLongitude = point.longitude();
                        } else {
                            vieVar = (vie) w5xVar2.getValue();
                            if (vieVar != null) {
                                dLongitude = vieVar.c;
                            } else {
                                dValueOf2 = null;
                            }
                            wceVar11.F0(574836251);
                            if (dValueOf != null && dValueOf2 != null) {
                                vlfVar.I(new apy(u.k("(", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf.doubleValue())}, 1)), ", ", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf2.doubleValue())}, 1)), ")")), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 0, 1022);
                                Unit unit = Unit.a;
                            }
                            wceVar11.w(false);
                            wceVar11.w(true);
                            jy9 jy9Var = jy9.r;
                            apy apyVar = new apy("Teleport");
                            zH = wceVar11.h(function30);
                            objO0 = wceVar11.o0();
                            if (zH || objO0 == pk5Var) {
                                objO0 = new bq5(function30, uhlVar2, (byte) 4);
                                wceVar11.R0(objO0);
                            }
                            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar11, 48, 4088);
                            wceVar11.w(true);
                            List list2 = igk.a;
                            o7l o7lVarJ2 = ut3.J0(l7lVar5, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            if (fqwVar.g() == 1.0f) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            o7l o7lVarN3 = jq6.n(1.0f, phw.e(o7lVarJ2, f), false);
                            zH2 = wceVar11.h(w5xVar2) | wceVar11.j(xfyVar);
                            objO1 = wceVar11.o0();
                            if (zH2 || objO1 == pk5Var) {
                                objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                                wceVar11.R0(objO1);
                            }
                            Function0 function31 = (Function0) objO1;
                            objO2 = wceVar11.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new cik();
                                wceVar11.R0(objO2);
                            }
                            cik cikVar = (cik) objO2;
                            objO3 = wceVar11.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new cpg((byte) 11);
                                wceVar11.R0(objO3);
                            }
                            Function1 function32 = (Function1) objO3;
                            gh5 gh5Var = mwr.h;
                            gh5 gh5Var2 = mwr.i;
                            zJ = wceVar11.j(xfyVar);
                            objO4 = wceVar11.o0();
                            if (zJ || objO4 == pk5Var) {
                                objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                                wceVar11.R0(objO4);
                            }
                            ftj.a.a(o7lVarN3, mekVar, xfyVar, null, function31, cikVar, null, function32, null, null, gh5Var, gh5Var2, null, null, null, (Function2) objO4, null, null, null, null, null, null, null, wceVar11, 12845104, 54, 0, 8352584);
                        }
                        dValueOf2 = Double.valueOf(dLongitude);
                        wceVar11.F0(574836251);
                        if (dValueOf != null) {
                            vlfVar.I(new apy(u.k("(", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf.doubleValue())}, 1)), ", ", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf2.doubleValue())}, 1)), ")")), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 0, 1022);
                            Unit unit2 = Unit.a;
                        }
                        wceVar11.w(false);
                        wceVar11.w(true);
                        jy9 jy9Var2 = jy9.r;
                        apy apyVar2 = new apy("Teleport");
                        zH = wceVar11.h(function30);
                        objO0 = wceVar11.o0();
                        if (zH) {
                            objO0 = new bq5(function30, uhlVar2, (byte) 4);
                            wceVar11.R0(objO0);
                        } else {
                            objO0 = new bq5(function30, uhlVar2, (byte) 4);
                            wceVar11.R0(objO0);
                        }
                        jy9Var2.E(apyVar2, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar11, 48, 4088);
                        wceVar11.w(true);
                        List list3 = igk.a;
                        o7l o7lVarJ3 = ut3.J0(l7lVar5, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        if (fqwVar.g() == 1.0f) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        o7l o7lVarN4 = jq6.n(1.0f, phw.e(o7lVarJ3, f), false);
                        zH2 = wceVar11.h(w5xVar2) | wceVar11.j(xfyVar);
                        objO1 = wceVar11.o0();
                        if (zH2) {
                            objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                            wceVar11.R0(objO1);
                        } else {
                            objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                            wceVar11.R0(objO1);
                        }
                        Function0 function33 = (Function0) objO1;
                        objO2 = wceVar11.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new cik();
                            wceVar11.R0(objO2);
                        }
                        cik cikVar2 = (cik) objO2;
                        objO3 = wceVar11.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new cpg((byte) 11);
                            wceVar11.R0(objO3);
                        }
                        Function1 function34 = (Function1) objO3;
                        gh5 gh5Var3 = mwr.h;
                        gh5 gh5Var4 = mwr.i;
                        zJ = wceVar11.j(xfyVar);
                        objO4 = wceVar11.o0();
                        if (zJ) {
                            objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                            wceVar11.R0(objO4);
                        } else {
                            objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                            wceVar11.R0(objO4);
                        }
                        ftj.a.a(o7lVarN4, mekVar, xfyVar, null, function33, cikVar2, null, function34, null, null, gh5Var3, gh5Var4, null, null, null, (Function2) objO4, null, null, null, null, null, null, null, wceVar11, 12845104, 54, 0, 8352584);
                    }
                    dValueOf = Double.valueOf(dLatitude);
                    point = (Point) uhlVar2.getValue();
                    if (point != null) {
                        dLongitude = point.longitude();
                    } else {
                        vieVar = (vie) w5xVar2.getValue();
                        if (vieVar != null) {
                            dLongitude = vieVar.c;
                        } else {
                            dValueOf2 = null;
                        }
                        wceVar11.F0(574836251);
                        if (dValueOf != null) {
                            vlfVar.I(new apy(u.k("(", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf.doubleValue())}, 1)), ", ", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf2.doubleValue())}, 1)), ")")), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 0, 1022);
                            Unit unit3 = Unit.a;
                        }
                        wceVar11.w(false);
                        wceVar11.w(true);
                        jy9 jy9Var3 = jy9.r;
                        apy apyVar3 = new apy("Teleport");
                        zH = wceVar11.h(function30);
                        objO0 = wceVar11.o0();
                        if (zH) {
                            objO0 = new bq5(function30, uhlVar2, (byte) 4);
                            wceVar11.R0(objO0);
                        } else {
                            objO0 = new bq5(function30, uhlVar2, (byte) 4);
                            wceVar11.R0(objO0);
                        }
                        jy9Var3.E(apyVar3, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar11, 48, 4088);
                        wceVar11.w(true);
                        List list4 = igk.a;
                        o7l o7lVarJ4 = ut3.J0(l7lVar5, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        if (fqwVar.g() == 1.0f) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        o7l o7lVarN5 = jq6.n(1.0f, phw.e(o7lVarJ4, f), false);
                        zH2 = wceVar11.h(w5xVar2) | wceVar11.j(xfyVar);
                        objO1 = wceVar11.o0();
                        if (zH2) {
                            objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                            wceVar11.R0(objO1);
                        } else {
                            objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                            wceVar11.R0(objO1);
                        }
                        Function0 function35 = (Function0) objO1;
                        objO2 = wceVar11.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new cik();
                            wceVar11.R0(objO2);
                        }
                        cik cikVar3 = (cik) objO2;
                        objO3 = wceVar11.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new cpg((byte) 11);
                            wceVar11.R0(objO3);
                        }
                        Function1 function36 = (Function1) objO3;
                        gh5 gh5Var5 = mwr.h;
                        gh5 gh5Var6 = mwr.i;
                        zJ = wceVar11.j(xfyVar);
                        objO4 = wceVar11.o0();
                        if (zJ) {
                            objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                            wceVar11.R0(objO4);
                        } else {
                            objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                            wceVar11.R0(objO4);
                        }
                        ftj.a.a(o7lVarN5, mekVar, xfyVar, null, function35, cikVar3, null, function36, null, null, gh5Var5, gh5Var6, null, null, null, (Function2) objO4, null, null, null, null, null, null, null, wceVar11, 12845104, 54, 0, 8352584);
                    }
                    dValueOf2 = Double.valueOf(dLongitude);
                    wceVar11.F0(574836251);
                    if (dValueOf != null) {
                        vlfVar.I(new apy(u.k("(", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf.doubleValue())}, 1)), ", ", String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf2.doubleValue())}, 1)), ")")), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 0, 1022);
                        Unit unit4 = Unit.a;
                    }
                    wceVar11.w(false);
                    wceVar11.w(true);
                    jy9 jy9Var4 = jy9.r;
                    apy apyVar4 = new apy("Teleport");
                    zH = wceVar11.h(function30);
                    objO0 = wceVar11.o0();
                    if (zH) {
                        objO0 = new bq5(function30, uhlVar2, (byte) 4);
                        wceVar11.R0(objO0);
                    } else {
                        objO0 = new bq5(function30, uhlVar2, (byte) 4);
                        wceVar11.R0(objO0);
                    }
                    jy9Var4.E(apyVar4, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar11, 48, 4088);
                    wceVar11.w(true);
                    List list5 = igk.a;
                    o7l o7lVarJ5 = ut3.J0(l7lVar5, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                    if (fqwVar.g() == 1.0f) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    o7l o7lVarN6 = jq6.n(1.0f, phw.e(o7lVarJ5, f), false);
                    zH2 = wceVar11.h(w5xVar2) | wceVar11.j(xfyVar);
                    objO1 = wceVar11.o0();
                    if (zH2) {
                        objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                        wceVar11.R0(objO1);
                    } else {
                        objO1 = new y2e((Object) w5xVar2, (Object) xfyVar, (byte) 23);
                        wceVar11.R0(objO1);
                    }
                    Function0 function37 = (Function0) objO1;
                    objO2 = wceVar11.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new cik();
                        wceVar11.R0(objO2);
                    }
                    cik cikVar4 = (cik) objO2;
                    objO3 = wceVar11.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new cpg((byte) 11);
                        wceVar11.R0(objO3);
                    }
                    Function1 function38 = (Function1) objO3;
                    gh5 gh5Var7 = mwr.h;
                    gh5 gh5Var8 = mwr.i;
                    zJ = wceVar11.j(xfyVar);
                    objO4 = wceVar11.o0();
                    if (zJ) {
                        objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                        wceVar11.R0(objO4);
                    } else {
                        objO4 = new voh(xfyVar, uhlVar2, (byte) 0);
                        wceVar11.R0(objO4);
                    }
                    ftj.a.a(o7lVarN6, mekVar, xfyVar, null, function37, cikVar4, null, function38, null, null, gh5Var7, gh5Var8, null, null, null, (Function2) objO4, null, null, null, null, null, null, null, wceVar11, 12845104, 54, 0, 8352584);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 9:
                String str = (String) obj9;
                String str2 = (String) obj4;
                String str3 = (String) obj6;
                String str4 = (String) obj5;
                x8g x8gVar = (x8g) obj8;
                cpy cpyVar4 = (cpy) obj7;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                boolean z4 = (iIntValue10 & 17) != 16;
                int i6 = iIntValue10 & 1;
                wce wceVar12 = (wce) rk5Var10;
                if (wceVar12.t0(i6, z4)) {
                    evg.m.u(str, str2, str3, str4, x8gVar, cpyVar4, wceVar12, 1572864);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 10:
                py8 py8Var = py8.d;
                Integer num = (Integer) obj9;
                Integer num2 = (Integer) obj4;
                Integer num3 = (Integer) obj7;
                xx8 xx8Var = (xx8) obj6;
                Function0 function39 = (Function0) obj8;
                Function0 function40 = (Function0) obj5;
                vvq vvqVar = (vvq) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                vvqVar.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(vvqVar) ? 4 : 2;
                }
                wce wceVar13 = (wce) rk5Var11;
                if (wceVar13.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    xvq xvqVar = new xvq(num, num2, num3, xx8Var, 128);
                    boolean zH9 = wceVar13.h(function39);
                    Object objO13 = wceVar13.o0();
                    if (zH9 || objO13 == pk5Var) {
                        objO13 = new zyp(function39, (byte) 7);
                        wceVar13.R0(objO13);
                    }
                    Function0 function41 = (Function0) objO13;
                    boolean zH10 = wceVar13.h(function40);
                    Object objO14 = wceVar13.o0();
                    if (zH10 || objO14 == pk5Var) {
                        objO14 = new zyp(function40, (byte) 8);
                        wceVar13.R0(objO14);
                    }
                    r9j.p(vvqVar, xvqVar, null, null, function41, (Function0) objO14, wceVar13, iIntValue11 & 14);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 11:
                w820 w820Var = (w820) obj9;
                Function1 function42 = (Function1) obj4;
                Function1 function43 = (Function1) obj7;
                Function2 function44 = (Function2) obj6;
                Function1 function45 = (Function1) obj5;
                Function0 function46 = (Function0) obj8;
                vfr vfrVar = (vfr) obj;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                vfrVar.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? ((wce) rk5Var12).h(vfrVar) : ((wce) rk5Var12).j(vfrVar) ? 4 : 2;
                }
                wce wceVar14 = (wce) rk5Var12;
                if (wceVar14.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    rgr.g(vfrVar, w820Var.e, w820Var.h, function42, function43, function44, function45, function46, null, wceVar14, iIntValue12 & 14);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            default:
                d020 d020Var = (d020) obj9;
                Function0 function47 = (Function0) obj8;
                Function0 function48 = (Function0) obj4;
                Function0 function49 = (Function0) obj7;
                Function0 function50 = (Function0) obj6;
                Function0 function51 = (Function0) obj5;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar15 = (wce) rk5Var13;
                if (wceVar15.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    fz10.j(d020Var.c, function47, function48, function49, function50, function51, null, wceVar15, 0);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ dl4(d020 d020Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4) {
        this.b = (byte) 12;
        this.d = d020Var;
        this.c = function0;
        this.e = function1;
        this.f = function2;
        this.g = function3;
        this.h = function4;
    }

    public /* synthetic */ dl4(u8g u8gVar, cpy cpyVar, u8g u8gVar2, cpy cpyVar2, il4 il4Var, Function0 function0) {
        this.b = (byte) 0;
        this.d = u8gVar;
        this.f = cpyVar;
        this.e = u8gVar2;
        this.g = cpyVar2;
        this.h = il4Var;
        this.c = function0;
    }

    public /* synthetic */ dl4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.c = obj6;
    }

    public /* synthetic */ dl4(Object obj, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = function1;
        this.f = function2;
        this.c = function0;
        this.g = function3;
        this.h = function4;
    }

    public /* synthetic */ dl4(String str, String str2, String str3, String str4, x8g x8gVar, cpy cpyVar) {
        this.b = (byte) 9;
        this.d = str;
        this.e = str2;
        this.g = str3;
        this.h = str4;
        this.c = x8gVar;
        this.f = cpyVar;
    }

    public /* synthetic */ dl4(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, bpy bpyVar) {
        this.b = (byte) 3;
        this.c = function0;
        this.d = function1;
        this.e = function2;
        this.f = function3;
        this.g = function4;
        this.h = bpyVar;
    }
}
