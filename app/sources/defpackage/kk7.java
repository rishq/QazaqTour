package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import com.mapbox.maps.Style;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kk7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kk7(bpy bpyVar, uhl uhlVar, Function1 function1, Object obj) {
        this.b = (byte) 29;
        this.c = bpyVar;
        this.e = uhlVar;
        this.d = function1;
        this.f = obj;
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
        o7l o7lVarI;
        o7l o7lVar;
        boolean z;
        bx8 bx8Var;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        byte b2 = 2;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.e;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nn1.q((our) obj6, (Function1) obj4, (Function1) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                yqk.o((t48) obj6, (uoy) obj4, (uoy) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                p510.j((ze8) obj6, (bt9) obj4, (Function0) obj3, (o7l) obj5, (rk5) obj, p45.i0(393));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                tb20.g((List) obj6, (xe9) obj4, (qks) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                c0f.h((wo9) obj6, (List) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                u8o.h((a7y) obj6, (Function0) obj3, (Function0) obj4, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                uf30.g((tfg) obj6, (zb30) obj4, (tfg) obj5, (o7l) obj3, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                hj30.l((qq4) obj6, (Function1) obj4, (Function0) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                els elsVar = (els) obj6;
                e3b e3bVar = (e3b) obj4;
                cpy cpyVar = (cpy) obj5;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ka3 ka3Var = jy9.c;
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    zis zisVar = ((i3b) elsVar.b).b;
                    if (zisVar == null || (o7lVarI = hzg.i(l7lVar, new g3b(zisVar))) == null) {
                        o7lVarI = l7lVar;
                        o7lVar = o7lVarI;
                    } else {
                        o7lVar = l7lVar;
                    }
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarI);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    Boolean bool = Boolean.FALSE;
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 6);
                        wceVar.R0(objO0);
                    }
                    ((Function2) e3bVar.invoke(cpyVar, bool, (Function1) objO0)).invoke(wceVar, 0);
                    wceVar.w(true);
                    mug mugVar = ((i3b) elsVar.b).c;
                    if (mugVar == null) {
                        wceVar.F0(-934449277);
                        wceVar.w(false);
                        z = true;
                    } else {
                        wceVar.F0(-934449276);
                        long j = mugVar.a;
                        boolean zG = wceVar.g(j);
                        Object objO1 = wceVar.o0();
                        if (zG || objO1 == pk5Var) {
                            objO1 = new jc8(j, (byte) 12);
                            wceVar.R0(objO1);
                        }
                        o7l o7lVarO0 = ln1.o0(o7lVar, (Function1) objO1);
                        mok mokVarC3 = rj3.c(ka3Var, false);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarO0);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC3, wa1Var);
                        h7z.f(wceVar, q2qVarP3, wa1Var2);
                        u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF3, wa1Var4);
                        gh5Var.invoke(wceVar, 0);
                        z = true;
                        wceVar.w(true);
                        wceVar.w(false);
                    }
                    wceVar.w(z);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((e3o) obj6).A((v4b) obj5, (Function0) obj3, (Function1) obj4, (rk5) obj, p45.i0(3081));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((t6b) obj6).e((b7b) obj4, (ix7) obj5, (jx7) obj3, (rk5) obj, p45.i0(3081));
                return Unit.a;
            case 11:
                nbb nbbVar = (nbb) obj6;
                z7b z7bVar = (z7b) obj5;
                g1d g1dVar = (g1d) obj3;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uhl uhlVarU = hvo.u(nbbVar.r, wceVar2, 0);
                    boolean zH = wceVar2.h(nbbVar);
                    Object objO2 = wceVar2.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new vab(nbbVar, function1);
                        wceVar2.R0(objO2);
                    }
                    vab vabVar = (vab) objO2;
                    Unit unit = Unit.a;
                    boolean zJ = wceVar2.j(nbbVar) | wceVar2.h(z7bVar);
                    Object objO3 = wceVar2.o0();
                    if (zJ || objO3 == pk5Var) {
                        objO3 = new v6b(nbbVar, z7bVar, continuation, b2);
                        wceVar2.R0(objO3);
                    }
                    isg.k(wceVar2, unit, (Function2) objO3);
                    hbb.a(((obb) uhlVarU.getValue()).a, ((obb) uhlVarU.getValue()).b, ((obb) uhlVarU.getValue()).c, vabVar, null, g1dVar != g1d.ALL, wceVar2, 4096);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 12:
                l6w l6wVar = (l6w) obj6;
                uab uabVar = (uab) obj4;
                tfg tfgVar = (tfg) obj5;
                Integer num = (Integer) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    egc egcVar = egc.w;
                    f7w f7wVar = f7w.Expanded;
                    Map mapE = sjk.e(new Pair(f7wVar, l6wVar), new Pair(f7w.Hidden, m6w.b));
                    boolean zJ2 = wceVar3.j(uabVar);
                    Object objO4 = wceVar3.o0();
                    if (zJ2 || objO4 == pk5Var) {
                        z7b z7bVar2 = new z7b(0, uabVar, uab.class, "onSheetManuallyDismissed", "onSheetManuallyDismissed()V", 0, (byte) 5);
                        wceVar3.R0(z7bVar2);
                        objO4 = z7bVar2;
                    }
                    dfh dfhVar = (dfh) objO4;
                    gh5 gh5VarK = szr.K(-932589787, wceVar3, new pk(tfgVar, num, uabVar, (byte) 17));
                    boolean zJ3 = wceVar3.j(uabVar);
                    Object objO5 = wceVar3.o0();
                    if (zJ3 || objO5 == pk5Var) {
                        objO5 = new cbb(uabVar, (byte) 1);
                        wceVar3.R0(objO5);
                    }
                    egcVar.j(null, gh5VarK, mapE, false, f7wVar, null, null, (Function1) objO5, null, null, (Function0) dfhVar, null, null, wceVar3, 24624, 0, 7017);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                oy2.r((c4i) obj6, (Function0) obj3, (Function0) obj4, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                dl5.w((mlb) obj6, (ygz) obj4, (pm9) obj5, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                doj.h((tfg) obj6, (kvb) obj4, (vi7) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                cvt.h((String) obj6, (xac) obj4, (qac) obj5, (Function2) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                o7l o7lVar2 = (o7l) obj6;
                t9c t9cVar = (t9c) obj5;
                iac iacVar = (iac) obj3;
                Function1 function2 = (Function1) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarI2 = hzg.i(phw.e(o7lVar2, 1.0f), pwt.b(y29.l));
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarI2, w19.d.d(wceVar4), bb20.k);
                    zfx.b.getClass();
                    float f = y29.D;
                    float f2 = y29.C;
                    o7l o7lVarG0 = ut3.G0(o7lVarN, f, f2);
                    x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.o, wceVar4, 0);
                    int iHashCode4 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP4 = wceVar4.p();
                    o7l o7lVarF4 = e78.F(wceVar4, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar4, q2qVarP4, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar4, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar4, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar4, o7lVarF4, wa1Var8);
                    nat.k(t9cVar, null, wceVar4, 0);
                    jy9.t.D(null, null, 0.0f, wceVar4, 0, 7);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar4, 48);
                    int iHashCode5 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP5 = wceVar4.p();
                    o7l o7lVarF5 = e78.F(wceVar4, o7lVarE);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, wa1Var5);
                    h7z.f(wceVar4, q2qVarP5, wa1Var6);
                    u.A(iHashCode5, wceVar4, wa1Var7, wceVar4, qa0Var2);
                    h7z.f(wceVar4, o7lVarF5, wa1Var8);
                    wac.c(iacVar, function2, wceVar4, 0);
                    fbc.a(iacVar, function2, ut3.H0(new uvh(1.0f, true), f2, 0.0f, 2), wceVar4, 0);
                    cac.c(iacVar, function2, wceVar4, 0);
                    wceVar4.w(true);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 18:
                return FlyoverAnimationView.e((hjd) obj6, (FlyoverAnimationView) obj4, (Style) obj5, (wje) obj3, (afr) obj);
            case 19:
                ((Integer) obj2).getClass();
                ((qsd) obj6).a((pl40) obj4, (ztd) obj5, (q5z) obj3, (rk5) obj, p45.i0(3081));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                wv7.n((dk2) obj6, (o7l) obj5, (Function1) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ml6.d((foq) obj6, (zd8) obj5, (Function0) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                i8z i8zVar = (i8z) obj6;
                Function1 function3 = (Function1) obj4;
                Function1 function4 = (Function1) obj5;
                Function1 function5 = (Function1) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (!wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    wceVar5.w0();
                } else if (i8zVar instanceof g8z) {
                    wceVar5.F0(1043388444);
                    g8z g8zVar = (g8z) i8zVar;
                    j800 j800Var = (j800) g8zVar.a.a.b.get(g8zVar.b.a);
                    c5q.q(j800Var.c, null, wceVar5, 0);
                    jy9.t.H(null, null, 0.0f, wceVar5, 0, 7);
                    c5q.q(j800Var.d, null, wceVar5, 0);
                    wceVar5.w(false);
                } else {
                    if (!(i8zVar instanceof h8z)) {
                        throw yjx.p(wceVar5, -1767458978, false);
                    }
                    wceVar5.F0(1043765931);
                    String str = ((u7e) wceVar5.n(q5j.a)).a;
                    String str2 = ((h8z) i8zVar).d.a;
                    boolean zH2 = wceVar5.h(function3) | wceVar5.h(function4) | wceVar5.h(str) | wceVar5.h(i8zVar) | wceVar5.h(function5);
                    Object objO6 = wceVar5.o0();
                    if (zH2 || objO6 == pk5Var) {
                        n9e n9eVar = new n9e(function3, function4, str, i8zVar, function5, (byte) 1);
                        wceVar5.R0(n9eVar);
                        objO6 = n9eVar;
                    }
                    c5q.r(str2, (Function0) objO6, wceVar5, 0);
                    wceVar5.w(false);
                }
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                z0v.l((m1i) obj6, (cpy) obj4, (o7l) obj5, (e1i) obj3, (rk5) obj, p45.i0(24585));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                nw4.m((x8g) obj6, (String) obj4, (bpy) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                zvz.m((e1i) obj6, (String) obj4, (Function0) obj3, (Function0) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                bcf bcfVar = (bcf) obj6;
                q31 q31Var = (q31) obj4;
                q2e q2eVar = (q2e) obj5;
                jv1 jv1Var = (jv1) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    hj30.q((xbf) bcfVar, q31Var, q2eVar, jv1Var, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                gn1.w((uvh) obj6, (String) obj4, (String) obj5, (String) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Function0 function0 = (Function0) obj3;
                o7l o7lVar3 = (o7l) obj6;
                Function0 function6 = (Function0) obj4;
                Function0 function7 = (Function0) obj5;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    j39 j39Var = (j39) wceVar7.n(lm5.h);
                    Object objO7 = wceVar7.o0();
                    if (objO7 == pk5Var) {
                        objO7 = b.d(new fp9(0.0f), vlf.t);
                        wceVar7.R0(objO7);
                    }
                    uhl uhlVar = (uhl) objO7;
                    boolean z2 = ((kkf) function0.invoke()).b;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarM = ga20.m(z2 ? owx.a(l7lVar2, Unit.a, es6.f) : l7lVar2, 1.0f);
                    mok mokVarC4 = rj3.c(jy9.c, false);
                    int iHashCode6 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP6 = wceVar7.p();
                    o7l o7lVarF6 = e78.F(wceVar7, o7lVarM);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    wa1 wa1Var9 = ik5.g;
                    h7z.f(wceVar7, mokVarC4, wa1Var9);
                    wa1 wa1Var10 = ik5.f;
                    h7z.f(wceVar7, q2qVarP6, wa1Var10);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    wa1 wa1Var11 = ik5.j;
                    h7z.b(wceVar7, numValueOf3, wa1Var11);
                    qa0 qa0Var3 = ik5.k;
                    h7z.e(wceVar7, qa0Var3);
                    wa1 wa1Var12 = ik5.d;
                    h7z.f(wceVar7, o7lVarF6, wa1Var12);
                    e78.d(wceVar7, yg8.n(phw.e(phw.g(o7lVar3, ((fp9) uhlVar.getValue()).b), 1.0f), ((kkf) function0.invoke()).c.a(wceVar7, 0).a, bb20.k));
                    boolean zH3 = wceVar7.h(j39Var);
                    Object objO8 = wceVar7.o0();
                    if (zH3 || objO8 == pk5Var) {
                        objO8 = new lvb(j39Var, uhlVar, (byte) 1);
                        wceVar7.R0(objO8);
                    }
                    o7l o7lVarF7 = eo1.F(l7lVar2, (Function1) objO8);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar7, 0);
                    int iHashCode7 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP7 = wceVar7.p();
                    o7l o7lVarF8 = e78.F(wceVar7, o7lVarF7);
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, x05VarA2, wa1Var9);
                    h7z.f(wceVar7, q2qVarP7, wa1Var10);
                    u.A(iHashCode7, wceVar7, wa1Var11, wceVar7, qa0Var3);
                    h7z.f(wceVar7, o7lVarF8, wa1Var12);
                    zfx.b.getClass();
                    float f3 = y29.C;
                    float f4 = y29.G;
                    o7l o7lVarI0 = ut3.I0(l7lVar2, f4, f3, f4, jkf.c);
                    WeakHashMap weakHashMap = p530.x;
                    o7l o7lVarE2 = phw.e(ut3.J0(o7lVarI0, 0.0f, uq50.j(wsy.a(wceVar7).p, wceVar7).d(), 0.0f, 0.0f, 13), 1.0f);
                    idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar7, 0);
                    int iHashCode8 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP8 = wceVar7.p();
                    o7l o7lVarF9 = e78.F(wceVar7, o7lVarE2);
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, iduVarA2, wa1Var9);
                    h7z.f(wceVar7, q2qVarP8, wa1Var10);
                    u.A(iHashCode8, wceVar7, wa1Var11, wceVar7, qa0Var3);
                    h7z.f(wceVar7, o7lVarF9, wa1Var12);
                    vlf vlfVar = vlf.j;
                    a8g a8gVar = a8g.SMALL;
                    String strD0 = uq50.d0(wceVar7, R.string.button_back_content_description);
                    String strD1 = uq50.d0(wceVar7, R.string.button_back_on_click_label);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    vlfVar.x(bx8.l, strD0, strD1, l7lVar2, false, a8gVar, null, ((kkf) function0.invoke()).a, function6, wceVar7, 16976896, 80);
                    e78.d(wceVar7, new uvh(1.0f, true));
                    if (((kkf) function0.invoke()).e) {
                        wceVar7.F0(-487000657);
                        vlfVar.x(new w8g(R.drawable.ic_share), uq50.d0(wceVar7, R.string.share_guide_overflow_option), null, e78.T(l7lVar2, "HeaderToolbar.ShareButton"), false, a8gVar, null, ((kkf) function0.invoke()).a, function7, wceVar7, 16977280, 80);
                        wceVar7.w(false);
                    } else {
                        wceVar7.F0(-486437914);
                        wceVar7.w(false);
                    }
                    wceVar7.w(true);
                    if (((kkf) function0.invoke()).d) {
                        wceVar7.F0(-1596178593);
                        j62.i(phw.e(o7lVar3, 1.0f), 0L, 0.0f, wceVar7, 0, 14);
                        wceVar7.w(false);
                    } else {
                        wceVar7.F0(-1596045014);
                        wceVar7.w(false);
                    }
                    wceVar7.w(true);
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            default:
                bpy bpyVar = (bpy) obj6;
                uhl uhlVar2 = (uhl) obj5;
                Function1 function8 = (Function1) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    String strC = bpyVar.c(wceVar8, 0);
                    put putVar = new put(0);
                    Object objO9 = wceVar8.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new dmf(uhlVar2, (byte) 0);
                        wceVar8.R0(objO9);
                    }
                    o7l o7lVarC = androidx.compose.foundation.b.c(l7l.b, false, strC, putVar, (Function0) objO9, 9);
                    idu iduVarA3 = hdu.a(al6.b, jy9.m, wceVar8, 48);
                    int iHashCode9 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP9 = wceVar8.p();
                    o7l o7lVarF10 = e78.F(wceVar8, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar4);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, iduVarA3, ik5.g);
                    h7z.f(wceVar8, q2qVarP9, ik5.f);
                    h7z.b(wceVar8, Integer.valueOf(iHashCode9), ik5.j);
                    h7z.e(wceVar8, ik5.k);
                    h7z.f(wceVar8, o7lVarF10, ik5.d);
                    vlf vlfVar2 = vlf.u;
                    uvh uvhVar = new uvh(1.0f, false);
                    cpy cpyVar2 = (cpy) function8.invoke(obj3);
                    viy viyVar = viy.Size150;
                    mx8 mx8Var3 = zfx.a;
                    f29 f29Var = f29.d;
                    vlfVar2.J(cpyVar2, uvhVar, null, f29Var, viyVar, 2, 1, null, null, null, wceVar8, 1794048, 900);
                    ofj ofjVar = ofj.p;
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        zfx.a.getClass();
                        mx8 mx8Var4 = mx8.a;
                        bx8Var = bx8.A;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var5 = mx8.a;
                        bx8Var = bx8.x;
                    }
                    ofjVar.o(bx8Var, null, null, m8g.Small, f29Var, wceVar8, 3120, 4);
                    wceVar8.w(true);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kk7(byte b, Object obj, Object obj2, Object obj3, Function1 function1) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.f = obj3;
        this.d = function1;
    }

    public /* synthetic */ kk7(byte b, int i, Object obj, Object obj2, Object obj3, Function1 function1) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.d = function1;
        this.f = obj3;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, Function0 function0, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.f = function0;
        this.e = obj3;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, Function0 function0, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.f = function0;
        this.d = function1;
    }

    public /* synthetic */ kk7(Object obj, Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.f = function0;
        this.d = function1;
        this.e = o7lVar;
    }

    public /* synthetic */ kk7(Function0 function0, o7l o7lVar, Function0 function1, Function0 function2) {
        this.b = (byte) 28;
        this.f = function0;
        this.c = o7lVar;
        this.d = function1;
        this.e = function2;
    }
}
