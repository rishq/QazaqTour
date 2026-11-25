package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import com.mapbox.maps.LayerPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mb(zm9 zm9Var, Function0 function0, Function1 function1, Function1 function2, o7l o7lVar, int i) {
        this.b = (byte) 10;
        this.d = zm9Var;
        this.e = function0;
        this.g = function1;
        this.f = function2;
        this.c = o7lVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        zfb zfbVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nat.a((h0p) obj7, (w820) obj6, (ufx) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pjf.n((apy) obj7, (o90) obj6, (o7l) obj3, (gh5) obj5, (gh5) obj4, (rk5) obj, p45.i0(27649));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((gjk) obj7).G0((kq3) obj6, (kq3) obj5, (lq3) obj4, (nq3) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 3:
                ((Integer) obj2).getClass();
                wx4.d((qw4) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (pw4) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                khg.f((guj) obj7, (vx6) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int i = CustomRouteDetailsActivity.z;
                ((CustomRouteDetailsActivity) obj7).t((qa7) obj6, (i1r) obj5, (u1o) obj4, (t77) obj3, (rk5) obj, p45.i0(32775));
                break;
            case 6:
                ((Integer) obj2).getClass();
                p9q.d((o87) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                gn1.h((rj7) obj7, (w5x) obj6, (lf7) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                nh60.f((x8g) obj7, (bpy) obj6, (bpy) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((evg) obj7).s((pm9) obj6, (Function0) obj5, (m8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(25009));
                break;
            case 10:
                ((Integer) obj2).getClass();
                nie.h((zm9) obj7, (Function0) obj6, (Function1) obj4, (Function1) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                nat.e((qy9) obj7, (Function1) obj4, (Function1) obj6, (Function0) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 12:
                bpy bpyVar = (bpy) obj7;
                Function0 function0 = (Function0) obj6;
                ufx ufxVar = (ufx) obj5;
                yiy yiyVar = (yiy) obj4;
                ujy ujyVar = (ujy) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gjk.g.D0(bpyVar, function0, ufxVar, yiyVar, ujyVar, wceVar, 196608);
                } else {
                    wceVar.w0();
                }
                break;
            case 13:
                lxm lxmVar = (lxm) obj7;
                e1i e1iVar = (e1i) obj6;
                ExploreFragment exploreFragment = (ExploreFragment) obj5;
                uhl uhlVar = (uhl) obj4;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                dgh[] dghVarArr = ExploreFragment.O;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rwm.a(lxmVar, szr.K(479602215, wceVar2, new bcb(e1iVar, exploreFragment, uhlVar, w5xVar, (byte) 0)), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
            case 14:
                tfg tfgVar = (tfg) obj7;
                tfg tfgVar2 = (tfg) obj6;
                gh5 gh5Var = (gh5) obj5;
                gh5 gh5Var2 = (gh5) obj4;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (((y50) uhlVar2.getValue()) == y50.Terrain) {
                        wceVar3.F0(108537338);
                        aij.c(tfgVar, lsh.National.getId(), ljp.b, wceVar3, 384);
                        aij.c(tfgVar2, lsh.Other.getId(), mjp.b, wceVar3, 384);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(109046668);
                        wceVar3.w(false);
                    }
                    gh5Var.invoke(wceVar3, 6);
                    gh5Var2.invoke(wceVar3, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            case 15:
                uhl uhlVar3 = (uhl) obj6;
                w5x w5xVar2 = (w5x) obj5;
                gh5 gh5Var3 = (gh5) obj4;
                gh5 gh5Var4 = (gh5) obj3;
                tth tthVar = (tth) obj;
                List list = (List) obj2;
                tthVar.getClass();
                list.getClass();
                agb agbVarV = ta20.v((bgb) obj7);
                List list2 = ((agbVarV == null || (zfbVar = agbVarV.a) == null) ? isg.H(new x8k[0]) : zfbVar.c).b;
                ArrayList arrayList = new ArrayList();
                for (Object obj8 : list2) {
                    if (obj8 instanceof gjp) {
                        arrayList.add(obj8);
                    }
                }
                tfg tfgVarC0 = isg.c0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj9 : list2) {
                    if (obj9 instanceof hjp) {
                        arrayList2.add(obj9);
                    }
                }
                tfg tfgVarC1 = isg.c0(arrayList2);
                if (((y50) uhlVar3.getValue()) != y50.Terrain) {
                    if (((Boolean) w5xVar2.getValue()).booleanValue()) {
                        String id = tsh.Default.getId();
                        gh5 gh5Var5 = new gh5(true, 97643404, new lk7(tfgVarC1, tfgVarC0, (byte) 23));
                        id.getClass();
                        tthVar.b(new LayerPosition(null, id, null), gh5Var5);
                    } else {
                        tsh tshVar = tsh.Default;
                        tthVar.a(tshVar.getId(), new gh5(true, 1266122729, new wu1(tfgVarC0, (byte) 4)));
                        String id2 = tshVar.getId();
                        gh5 gh5Var6 = new gh5(true, 1445814485, new wu1(tfgVarC1, (byte) 5));
                        id2.getClass();
                        tthVar.b(new LayerPosition(null, id2, null), gh5Var6);
                    }
                }
                new luq(new j3h(new gh5(true, -393724522, new mb((Object) tfgVarC0, (Object) tfgVarC1, (Object) gh5Var3, (Object) gh5Var4, (Object) uhlVar3, (byte) 14)), (byte) 11), false ? (byte) 1 : (byte) 0).invoke(tthVar, list);
                break;
            case 16:
                ((Integer) obj2).getClass();
                oie.l((eeb) obj7, (g1s) obj6, (ycd) obj5, (ycd) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                nie.i((String) obj7, (m4g) obj6, (Function0) obj5, (o7l) obj3, (String) obj4, (rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                k4q.h((h7f) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                e250.s((scf) obj7, (SnapshotStateList) obj6, (mbf) obj5, (nbf) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                cb60.h((o7l) obj3, (lnh) obj7, (Function1) obj4, (Function1) obj6, (gh5) obj5, (rk5) obj, p45.i0(24577));
                break;
            case 21:
                ((Integer) obj2).getClass();
                dl5.o((xt20) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 22:
                o7l o7lVar = (o7l) obj3;
                yho yhoVar = (yho) obj7;
                Function1 function1 = (Function1) obj4;
                qmf qmfVar = (qmf) obj6;
                Function1 function2 = (Function1) obj5;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarI = hzg.i(o7lVar, pwt.b(y29.l));
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarI, w19.d.d(wceVar4), bb20.k);
                    zfx.b.getClass();
                    float f = y29.D;
                    float f2 = y29.C;
                    o7l o7lVarG0 = ut3.G0(o7lVarN, f, f2);
                    x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.o, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    tho.g(yhoVar, function1, wceVar4, 0);
                    jy9.t.D(null, null, 0.0f, wceVar4, 0, 7);
                    idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar4, 48);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, l7lVar);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    tfg tfgVar3 = qmfVar.c;
                    bmf bmfVar = qmfVar.a;
                    Object objO0 = wceVar4.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new bxe((byte) 20);
                        wceVar4.R0(objO0);
                    }
                    Function1 function3 = (Function1) objO0;
                    bpy bpyVar2 = new bpy(R.string.accessibility_heatmap_activity_picker);
                    boolean zH = wceVar4.h(function2);
                    Object objO1 = wceVar4.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new k5a(function2, (byte) 10);
                        wceVar4.R0(objO1);
                    }
                    Function1 function4 = (Function1) objO1;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    emf.a(tfgVar3, bmfVar, function3, bpyVar2, function4, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), wceVar4, 384);
                    tfg tfgVar4 = qmfVar.d;
                    ymf ymfVar = qmfVar.b;
                    Object objO2 = wceVar4.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new bxe((byte) 21);
                        wceVar4.R0(objO2);
                    }
                    Function1 function5 = (Function1) objO2;
                    bpy bpyVar3 = new bpy(R.string.accessibility_heatmap_time_range_picker);
                    boolean zH2 = wceVar4.h(function2);
                    Object objO3 = wceVar4.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new k5a(function2, (byte) 11);
                        wceVar4.R0(objO3);
                    }
                    Function1 function6 = (Function1) objO3;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    emf.a(tfgVar4, ymfVar, function5, bpyVar3, function6, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), wceVar4, 384);
                    wceVar4.w(true);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 23:
                gqf gqfVar = (gqf) obj7;
                i1r i1rVar = (i1r) obj6;
                Function1 function7 = (Function1) obj4;
                Function1 function8 = (Function1) obj5;
                Function1 function9 = (Function1) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    String str = ((u7e) wceVar5.n(q5j.a)).a;
                    Object objO4 = wceVar5.o0();
                    if (objO4 == pk5Var) {
                        objO4 = b.b(-1);
                        wceVar5.R0(objO4);
                    }
                    hqw hqwVar = (hqw) objO4;
                    Object objO5 = wceVar5.o0();
                    if (objO5 == pk5Var) {
                        objO5 = b.b(-1);
                        wceVar5.R0(objO5);
                    }
                    hqw hqwVar2 = (hqw) objO5;
                    Object objO6 = wceVar5.o0();
                    if (objO6 == pk5Var) {
                        objO6 = b.d(Boolean.FALSE, vlf.t);
                        wceVar5.R0(objO6);
                    }
                    uhl uhlVar4 = (uhl) objO6;
                    Integer numValueOf2 = Integer.valueOf(hqwVar.g());
                    Integer numValueOf3 = Integer.valueOf(hqwVar2.g());
                    Object objO7 = wceVar5.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new snc(hqwVar, hqwVar2, uhlVar4, null, (byte) 10);
                        wceVar5.R0(objO7);
                    }
                    isg.m(numValueOf2, numValueOf3, (Function2) objO7, wceVar5);
                    e78.d(wceVar5, phw.g(l7lVar, y29.E));
                    j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
                    j42 j42Var2 = new j42(y29.A, true, new b31((byte) 25));
                    o7l o7lVarX = phw.x(l7lVar, 2);
                    Object objO8 = wceVar5.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new g32(hqwVar, (byte) 15);
                        wceVar5.R0(objO8);
                    }
                    c5q.g(eo1.F(o7lVarX, (Function1) objO8), j42Var, j42Var2, null, 0, 0, szr.K(1703742811, wceVar5, new kqf(gqfVar, i1rVar, function7, function8, function9, str, hqwVar2, uhlVar4, (byte) 0)), wceVar5, 1572864, 56);
                } else {
                    wceVar5.w0();
                }
                break;
            case 24:
                ((Integer) obj2).getClass();
                fos.m((usf) obj7, (Function1) obj4, (Function0) obj6, (o7l) obj3, (e1i) obj5, (rk5) obj, p45.i0(9));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                ((gjk) obj7).H0((k6a) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(196609));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                e250.x((c6x) obj7, (Function0) obj6, (Function0) obj5, (pog) obj4, (o7l) obj3, (rk5) obj, p45.i0(4097));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                tfg tfgVar5 = (tfg) obj7;
                Integer num = (Integer) obj6;
                Function1 function10 = (Function1) obj4;
                Function2 function11 = (Function2) obj5;
                Function0 function12 = (Function0) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(l7lVar, y29.C);
                    x05 x05VarA2 = v05.a(new j42(auh.b, true, new b31((byte) 25)), jy9.p, wceVar6, 54);
                    int iHashCode3 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP3 = wceVar6.p();
                    o7l o7lVarF3 = e78.F(wceVar6, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA2, ik5.g);
                    h7z.f(wceVar6, q2qVarP3, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF3, ik5.d);
                    isi.z(tfgVar5, num, function10, function11, wceVar6, 0);
                    fb20.j.x(tfgVar5.b.size() < 3, szr.K(-1619638862, wceVar6, new zw(function12, (byte) 19)), wceVar6, 432);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                tki tkiVar = (tki) obj7;
                ygz ygzVar = (zgz) obj6;
                xyb xybVar = (xyb) ((i60) obj5).k;
                w5x w5xVar3 = (w5x) obj4;
                w5x w5xVar4 = (w5x) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                chg chgVar = chg.m;
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    wceVar7.w0();
                } else if (((eli) w5xVar3.getValue()).g) {
                    wceVar7.F0(-1287093972);
                    chgVar.q(tkiVar, ((zi) w5xVar4.getValue()).c, wceVar7, 392);
                    wceVar7.w(false);
                } else {
                    wceVar7.F0(-1286755421);
                    chgVar.t(tkiVar, ygzVar, xybVar.a(), xybVar.e(), wceVar7, 24648);
                    wceVar7.w(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ((chg) obj7).t((tki) obj6, (ygz) obj5, (ehb) obj4, (osy) obj3, (rk5) obj, p45.i0(24649));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mb(qy9 qy9Var, Function1 function1, Function1 function2, Function0 function0, Function0 function3, int i) {
        this.b = (byte) 11;
        this.d = qy9Var;
        this.g = function1;
        this.e = function2;
        this.f = function0;
        this.c = function3;
    }

    public /* synthetic */ mb(gqf gqfVar, i1r i1rVar, Function1 function1, Function1 function2, Function1 function3) {
        this.b = (byte) 23;
        this.d = gqfVar;
        this.e = i1rVar;
        this.g = function1;
        this.f = function2;
        this.c = function3;
    }

    public /* synthetic */ mb(usf usfVar, Function1 function1, Function0 function0, o7l o7lVar, e1i e1iVar, int i) {
        this.b = (byte) 24;
        this.d = usfVar;
        this.g = function1;
        this.e = function0;
        this.c = o7lVar;
        this.f = e1iVar;
    }

    public /* synthetic */ mb(tfg tfgVar, Integer num, Function1 function1, Function2 function2, Function0 function0) {
        this.b = (byte) 27;
        this.d = tfgVar;
        this.e = num;
        this.g = function1;
        this.f = function2;
        this.c = function0;
    }

    public /* synthetic */ mb(o7l o7lVar, lnh lnhVar, Function1 function1, Function1 function2, gh5 gh5Var, int i) {
        this.b = (byte) 20;
        this.c = o7lVar;
        this.d = lnhVar;
        this.g = function1;
        this.e = function2;
        this.f = gh5Var;
    }

    public /* synthetic */ mb(o7l o7lVar, yho yhoVar, Function1 function1, qmf qmfVar, Function1 function2) {
        this.b = (byte) 22;
        this.c = o7lVar;
        this.d = yhoVar;
        this.g = function1;
        this.e = qmfVar;
        this.f = function2;
    }

    public /* synthetic */ mb(apy apyVar, o90 o90Var, o7l o7lVar, gh5 gh5Var, gh5 gh5Var2, int i) {
        this.b = (byte) 1;
        this.d = apyVar;
        this.e = o90Var;
        this.c = o7lVar;
        this.f = gh5Var;
        this.g = gh5Var2;
    }

    public /* synthetic */ mb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = obj5;
    }

    public /* synthetic */ mb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = obj5;
    }

    public /* synthetic */ mb(String str, m4g m4gVar, Function0 function0, o7l o7lVar, String str2, int i) {
        this.b = (byte) 17;
        this.d = str;
        this.e = m4gVar;
        this.f = function0;
        this.c = o7lVar;
        this.g = str2;
    }
}
