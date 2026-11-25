package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n14 implements Function2 {
    public final /* synthetic */ byte b = 5;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ n14(jhz jhzVar, pm9 pm9Var, boolean z, ygz ygzVar, z930 z930Var, n0g n0gVar, Function0 function0, o7l o7lVar, int i) {
        this.d = jhzVar;
        this.f = pm9Var;
        this.c = z;
        this.h = ygzVar;
        this.i = z930Var;
        this.j = n0gVar;
        this.g = function0;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit;
        boolean z;
        int i;
        l7l l7lVar;
        byte b;
        float f;
        byte b2 = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar2 = l7l.b;
        Object obj3 = this.j;
        Object obj4 = this.f;
        Object obj5 = this.i;
        Object obj6 = this.e;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.d;
        switch (b2) {
            case 0:
                vlf vlfVar = vlf.t;
                File file = (File) obj9;
                o7l o7lVar = (o7l) obj6;
                gaw gawVar = (gaw) obj4;
                Function0 function0 = (Function0) obj8;
                Function0 function1 = (Function0) obj7;
                Integer num = (Integer) obj3;
                Function0 function2 = (Function0) obj5;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ka3 ka3Var = jy9.f;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = b.d(file, vlfVar);
                        wceVar.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(Boolean.FALSE, vlfVar);
                        wceVar.R0(objO1);
                    }
                    uhl uhlVar2 = (uhl) objO1;
                    boolean z2 = this.c;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    boolean zI = wceVar.i(z2) | wceVar.j(file);
                    Object objO2 = wceVar.o0();
                    if (zI || objO2 == pk5Var) {
                        objO2 = new p1(z2, file, uhlVar, uhlVar2, (Continuation) null);
                        wceVar.R0(objO2);
                    }
                    isg.m(file, boolValueOf, (Function2) objO2, wceVar);
                    WeakHashMap weakHashMap = p530.x;
                    gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, gogVarJ.a() + y29.I, 7), y29.G, 0.0f, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                    File file2 = (File) uhlVar.getValue();
                    fk3 fk3Var = fk3.a;
                    if (file2 == null) {
                        wceVar.F0(-1954088795);
                        wceVar.w(false);
                        function2 = function2;
                        unit = null;
                    } else {
                        wceVar.F0(-1954088794);
                        String strD0 = uq50.d0(wceVar, R.string.observation_logbook_entry_content_description);
                        o7l o7lVarN = phw.n(l7lVar2, a8g.MEDIUM.m10getAccessibleSizeD9Ej5fM());
                        String strD1 = uq50.d0(wceVar, R.string.observation_logbook_entry_click_action);
                        boolean zH = wceVar.h(function2);
                        Object objO3 = wceVar.o0();
                        if (zH || objO3 == pk5Var) {
                            objO3 = new aj(function2, (byte) 5);
                            wceVar.R0(objO3);
                        }
                        o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarN, false, strD1, null, (Function0) objO3, 13);
                        boolean zH2 = wceVar.h(strD0);
                        Object objO4 = wceVar.o0();
                        if (zH2 || objO4 == pk5Var) {
                            objO4 = new uk(strD0, (byte) 9);
                            wceVar.R0(objO4);
                        }
                        oie.h(file2, num, fk3Var.a(yhv.c(o7lVarC, false, (Function1) objO4), ka3Var), wceVar, 0);
                        Unit unit2 = Unit.a;
                        wceVar.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar.F0(-1953290730);
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        v5g.f(ex8.h, a8g.MEDIUM, function2, uq50.d0(wceVar, R.string.observation_logbook_entry_click_action), uq50.d0(wceVar, R.string.observation_logbook_entry_content_description), fk3Var.a(l7lVar2, ka3Var), wceVar, 48, 0);
                        Unit unit3 = Unit.a;
                        z = false;
                        wceVar.w(false);
                    } else {
                        z = false;
                        wceVar.F0(-1725603156);
                        wceVar.w(false);
                    }
                    if (file == null) {
                        wceVar.F0(-1952796312);
                        wceVar.w(z);
                    } else {
                        wceVar.F0(-1952796311);
                        boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
                        o7l o7lVarA = fk3Var.a(l7lVar2, ka3Var);
                        boolean zJ = wceVar.j(file);
                        Object objO5 = wceVar.o0();
                        if (zJ || objO5 == pk5Var) {
                            objO5 = new ga(file, uhlVar, uhlVar2, (byte) 12);
                            wceVar.R0(objO5);
                        }
                        oie.c(file, num, zBooleanValue, (Function0) objO5, o7lVarA, wceVar, 0);
                        Unit unit4 = Unit.a;
                        wceVar.w(false);
                    }
                    o7l o7lVarA2 = fk3Var.a(l7lVar2, jy9.g);
                    boolean zH3 = wceVar.h(function0);
                    Object objO6 = wceVar.o0();
                    if (zH3 || objO6 == pk5Var) {
                        objO6 = new aj(function0, (byte) 4);
                        wceVar.R0(objO6);
                    }
                    egj.H(gawVar, o7lVarA2, (Function0) objO6, wceVar, 0);
                    v5g.f(new w8g(R.drawable.ic_denali_image_plus), a8g.MEDIUM, function1, uq50.d0(wceVar, R.string.observation_upload_click_action), uq50.d0(wceVar, R.string.observation_upload_content_description), fk3Var.a(l7lVar2, jy9.h), wceVar, 48, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                br7 br7Var = (br7) obj9;
                lf7 lf7Var = (lf7) obj6;
                kif kifVar = (kif) obj4;
                w5x w5xVar = (w5x) obj8;
                ejo ejoVar = (ejo) obj7;
                w5x w5xVar2 = (w5x) obj5;
                w5x w5xVar3 = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zJ2 = wceVar2.j(kifVar);
                    Object objO7 = wceVar2.o0();
                    if (zJ2 || objO7 == pk5Var) {
                        i = 0;
                        objO7 = new ji7(kifVar, (byte) 0);
                        wceVar2.R0(objO7);
                    } else {
                        i = 0;
                    }
                    mcj.r(br7Var, lf7Var, (Function0) objO7, wceVar2, i);
                    waj.u(br7Var, wceVar2, i);
                    lqq lqqVar = ((fh7) w5xVar.getValue()).c;
                    tfg tfgVar = ((fh7) w5xVar.getValue()).a;
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    for (umq umqVar : tfgVar.b) {
                        arrayList.add(aij.R(umq.a(umqVar, ulq.a(umqVar.a, ((fh7) w5xVar.getValue()).b))));
                    }
                    y9a y9aVar = y9a.b;
                    umq umqVar2 = ((fh7) w5xVar.getValue()).d;
                    bti.l(y9aVar, arrayList, umqVar2 != null ? aij.R(umq.a(umqVar2, true)) : null, lqqVar != null, lqqVar == null, lqqVar, wceVar2, 6, 0);
                    wq60.e(ejoVar.a, ejoVar.d, w5xVar2, this.c, lf7Var, wceVar2, 0);
                    wq60.m(w5xVar2, ((mek) w5xVar3.getValue()).a.g, lf7Var, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                ((s2l) obj9).r((Function0) obj8, (bpy) obj4, (o7l) obj6, (cpy) obj7, (fu9) obj5, this.c, (hu9) obj3, (rk5) obj, p45.i0(818085937));
                return Unit.a;
            case 3:
                o7l o7lVar2 = (o7l) obj6;
                cpy cpyVar = (cpy) obj9;
                String str = (String) obj4;
                cpy cpyVar2 = (cpy) obj5;
                apy apyVar = (apy) obj3;
                Function0 function3 = (Function0) obj8;
                Function0 function4 = (Function0) obj7;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 0);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, o7lVar2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar3, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar3, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar3, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar3, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar3, o7lVarF2, wa1Var4);
                    j42 j42Var = new j42(8.0f, true, new e42(ia3Var, (byte) 0));
                    ja3 ja3Var = jy9.m;
                    l7l l7lVar3 = l7l.b;
                    o7l o7lVarX = phw.x(l7lVar3, 2);
                    idu iduVarA = hdu.a(j42Var, ja3Var, wceVar3, 54);
                    int iHashCode3 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP3 = wceVar3.p();
                    o7l o7lVarF3 = e78.F(wceVar3, o7lVarX);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, iduVarA, wa1Var);
                    h7z.f(wceVar3, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF3, wa1Var4);
                    if (str == null) {
                        wceVar3.F0(-341123602);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(-341123601);
                        p45.c(str, null, phw.r(phw.g(hzg.i(l7lVar3, pwt.a), 32.0f), 32.0f), null, ofj.h, wceVar3, 1572912, 4024);
                        Unit unit5 = Unit.a;
                        wceVar3.w(false);
                    }
                    vlf vlfVar2 = vlf.u;
                    vlfVar2.J(cpyVar2, null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 1022);
                    vlfVar2.I(apyVar, null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                    wceVar3.w(true);
                    if (cpyVar == null) {
                        wceVar3.F0(-1450538595);
                        wceVar3.w(false);
                        b = 0;
                        l7lVar = l7lVar3;
                    } else {
                        wceVar3.F0(-1450538594);
                        l7lVar = l7lVar3;
                        vlfVar2.I(cpyVar, ut3.J0(l7lVar3, 0.0f, 8.0f, 0.0f, 0.0f, 13), null, null, null, 0, 3, null, null, null, wceVar3, 1572912, 0, 956);
                        Unit unit6 = Unit.a;
                        b = 0;
                        wceVar3.w(false);
                    }
                    j42 j42Var2 = new j42(yg8.w(wceVar3, R.dimen.space_200), true, new e42(ia3Var, b));
                    o7l o7lVarX2 = phw.x(l7lVar, 2);
                    idu iduVarA2 = hdu.a(j42Var2, ja3Var, wceVar3, 48);
                    int iHashCode4 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP4 = wceVar3.p();
                    o7l o7lVarF4 = e78.F(wceVar3, o7lVarX2);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, iduVarA2, wa1Var);
                    h7z.f(wceVar3, q2qVarP4, wa1Var2);
                    u.A(iHashCode4, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF4, wa1Var4);
                    if (cpyVar != null) {
                        f = 22.0f;
                    } else {
                        zfx.b.getClass();
                        f = y29.E;
                    }
                    float f2 = f;
                    egc egcVar = egc.p;
                    egcVar.t(dpy.f(uq50.d0(wceVar3, R.string.report)), ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, null, function3, 0, 0, wceVar3, 0, 108);
                    if (this.c) {
                        wceVar3.F0(-1930022695);
                        egcVar.t(dpy.f(uq50.d0(wceVar3, R.string.explore_the_trail)), ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, null, function4, 0, 0, wceVar3, 0, 108);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(-1929741122);
                        wceVar3.w(false);
                    }
                    wceVar3.w(true);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                gn1.q((String) obj9, (String) obj6, (String) obj4, (String) obj7, this.c, (tfg) obj5, (Function0) obj8, (a4e) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                p2j.i((blv) obj9, (vjv) obj6, (nz5) obj4, this.c, (Function0) obj8, (Function1) obj5, (Function0) obj7, (Function1) obj3, (rk5) obj, p45.i0(585));
                return Unit.a;
            case 6:
                zyu zyuVar = (zyu) obj9;
                pz6 pz6Var = (pz6) obj6;
                vn9 vn9Var = (vn9) obj4;
                Function0 function5 = (Function0) obj8;
                Function0 function6 = (Function0) obj7;
                Function0 function7 = (Function0) obj5;
                Function0 function8 = (Function0) obj3;
                fhx fhxVar = (fhx) obj;
                fhxVar.getClass();
                qz6 qz6Var = qz6.Measure;
                boolean z3 = this.c;
                int i2 = ((znk) CollectionsKt.U(fhxVar.j(qz6Var, new gh5(true, 1594241536, new hg2((byte) 9, (Object) pz6Var, (Object) vn9Var, (Object) function5, (Object) function6, (Object) function7, (Object) function8, z3))))).S(e96.b(0, 0, 0, 0, 15)).b;
                long j = ((b96) obj2).a;
                boolean z4 = i2 <= b96.h(j);
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(qz6.Content, new gh5(true, 1111317964, new ud1(z4, z4 ? phw.e(l7lVar2, 1.0f) : szr.Q(l7lVar2, zyuVar, true, false), pz6Var, vn9Var, z3, function5, function6, function7, function8))))).S(j);
                return ook.w0(fhxVar, b96.h(j), jdqVarS.c, new c53(jdqVarS, (byte) 26));
            case 7:
                ((Integer) obj2).getClass();
                fti.B((pz6) obj9, (vn9) obj4, this.c, (Function0) obj8, (Function0) obj7, (Function0) obj5, (Function0) obj3, (o7l) obj6, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                ghz.a((jhz) obj9, (pm9) obj4, this.c, (ygz) obj7, (z930) obj5, (n0g) obj3, (Function0) obj8, (o7l) obj6, (rk5) obj, p45.i0(9));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                thj.y((Set) obj9, this.c, (Function0) obj8, (Function0) obj7, (o7l) obj6, (Function0) obj5, (Function0) obj4, (uwl) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ n14(br7 br7Var, lf7 lf7Var, kif kifVar, w5x w5xVar, ejo ejoVar, w5x w5xVar2, boolean z, uhl uhlVar) {
        this.d = br7Var;
        this.e = lf7Var;
        this.f = kifVar;
        this.g = w5xVar;
        this.h = ejoVar;
        this.i = w5xVar2;
        this.c = z;
        this.j = uhlVar;
    }

    public /* synthetic */ n14(s2l s2lVar, Function0 function0, bpy bpyVar, o7l o7lVar, cpy cpyVar, fu9 fu9Var, boolean z, hu9 hu9Var, int i) {
        this.d = s2lVar;
        this.g = function0;
        this.f = bpyVar;
        this.e = o7lVar;
        this.h = cpyVar;
        this.i = fu9Var;
        this.c = z;
        this.j = hu9Var;
    }

    public /* synthetic */ n14(o7l o7lVar, cpy cpyVar, String str, cpy cpyVar2, apy apyVar, Function0 function0, boolean z, Function0 function1) {
        this.e = o7lVar;
        this.d = cpyVar;
        this.f = str;
        this.i = cpyVar2;
        this.j = apyVar;
        this.g = function0;
        this.c = z;
        this.h = function1;
    }

    public /* synthetic */ n14(zyu zyuVar, pz6 pz6Var, vn9 vn9Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        this.d = zyuVar;
        this.e = pz6Var;
        this.f = vn9Var;
        this.c = z;
        this.g = function0;
        this.h = function1;
        this.i = function2;
        this.j = function3;
    }

    public /* synthetic */ n14(blv blvVar, vjv vjvVar, nz5 nz5Var, boolean z, Function0 function0, Function1 function1, Function0 function2, Function1 function3, int i) {
        this.d = blvVar;
        this.e = vjvVar;
        this.f = nz5Var;
        this.c = z;
        this.g = function0;
        this.i = function1;
        this.h = function2;
        this.j = function3;
    }

    public /* synthetic */ n14(pz6 pz6Var, vn9 vn9Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, int i) {
        this.d = pz6Var;
        this.f = vn9Var;
        this.c = z;
        this.g = function0;
        this.h = function1;
        this.i = function2;
        this.j = function3;
        this.e = o7lVar;
    }

    public /* synthetic */ n14(File file, boolean z, o7l o7lVar, gaw gawVar, Function0 function0, Function0 function1, Integer num, Function0 function2) {
        this.d = file;
        this.c = z;
        this.e = o7lVar;
        this.f = gawVar;
        this.g = function0;
        this.h = function1;
        this.j = num;
        this.i = function2;
    }

    public /* synthetic */ n14(String str, String str2, String str3, String str4, boolean z, tfg tfgVar, Function0 function0, a4e a4eVar, int i) {
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.h = str4;
        this.c = z;
        this.i = tfgVar;
        this.g = function0;
        this.j = a4eVar;
    }

    public /* synthetic */ n14(Set set, boolean z, Function0 function0, Function0 function1, o7l o7lVar, Function0 function2, Function0 function3, uwl uwlVar, int i) {
        this.d = set;
        this.c = z;
        this.g = function0;
        this.h = function1;
        this.e = o7lVar;
        this.i = function2;
        this.f = function3;
        this.j = uwlVar;
    }
}
