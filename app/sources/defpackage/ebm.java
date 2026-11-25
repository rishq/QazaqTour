package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ebm implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ ebm(ks ksVar, jim jimVar, npm npmVar, kpl kplVar, t6m t6mVar, aum aumVar, jpo jpoVar, ipo ipoVar, zum zumVar, boolean z, Function0 function0, o7l o7lVar, int i) {
        this.g = ksVar;
        this.h = jimVar;
        this.e = npmVar;
        this.i = kplVar;
        this.j = t6mVar;
        this.f = aumVar;
        this.k = jpoVar;
        this.l = ipoVar;
        this.c = zumVar;
        this.d = z;
        this.m = function0;
        this.n = o7lVar;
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
        lpq lpqVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.n;
        Object obj4 = this.c;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.f;
        Object obj8 = this.j;
        Object obj9 = this.m;
        Object obj10 = this.i;
        Object obj11 = this.e;
        Object obj12 = this.h;
        Object obj13 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u2j.f((ks) obj13, (jim) obj12, (npm) obj11, (kpl) obj10, (t6m) obj8, (aum) obj7, (jpo) obj6, (ipo) obj5, (zum) obj4, this.d, (Function0) obj9, (o7l) obj3, (rk5) obj, p45.i0(153354241));
                break;
            case 1:
                zum zumVar = (zum) obj4;
                w5x w5xVar = (w5x) obj13;
                npm npmVar = (npm) obj11;
                w5x w5xVar2 = (w5x) obj12;
                ugm ugmVar = (ugm) obj10;
                w5x w5xVar3 = (w5x) obj8;
                aum aumVar = (aum) obj7;
                Function1 function1 = (Function1) obj6;
                i4m i4mVar = (i4m) obj5;
                dpm dpmVar = (dpm) obj9;
                w5x w5xVar4 = (w5x) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.e, jy9.p, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    if (!(((jtq) w5xVar.getValue()).f instanceof ug8) || ((jtq) w5xVar.getValue()).l == null) {
                        wceVar.F0(-230625340);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-230919406);
                        ilq ilqVar = ((jtq) w5xVar.getValue()).l;
                        sm30.f((ilqVar == null || (lpqVar = ilqVar.h) == null) ? null : Double.valueOf(lpqVar.a), ((jtq) w5xVar.getValue()).i, wceVar, 0);
                        zfx.b.getClass();
                        jwo.t(l7lVar, y29.C, wceVar, false);
                    }
                    jlq jlqVar = (jlq) ((jtq) w5xVar.getValue()).o.getValue();
                    boolean z = this.d;
                    if (jlqVar == null || z || npmVar.h || ((bum) w5xVar2.getValue()).b != null) {
                        jlqVar = null;
                    }
                    if (jlqVar == null) {
                        wceVar.F0(-230354029);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-230354028);
                        boolean zH = wceVar.h(ugmVar) | wceVar.j(jlqVar);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new nam(ugmVar, jlqVar, (byte) 7);
                            wceVar.R0(objO0);
                        }
                        tsi.n(jlqVar, null, (Function0) objO0, wceVar, 0);
                        Unit unit = Unit.a;
                        wceVar.w(false);
                    }
                    cpx cpxVar = (cpx) w5xVar3.getValue();
                    if (cpxVar == null || z) {
                        cpxVar = null;
                    }
                    if (cpxVar == null) {
                        wceVar.F0(-229797362);
                        wceVar.w(false);
                        z = z;
                    } else {
                        wceVar.F0(-229797361);
                        float f = hw9.a;
                        a0t a0tVar = a0t.g;
                        String str = cpxVar.c;
                        if (str == null) {
                            str = null;
                        }
                        apy apyVar = cpxVar.a;
                        bpy bpyVar = new bpy(R.string.title_select_trail_for_recording);
                        bpy bpyVar2 = cpxVar.b;
                        y29 y29Var = y29.a;
                        boolean zJ = wceVar.j(aumVar) | wceVar.h(function1) | wceVar.j(cpxVar);
                        Object objO1 = wceVar.o0();
                        if (zJ || objO1 == pk5Var) {
                            objO1 = new ijd(aumVar, function1, cpxVar, (byte) 17);
                            wceVar.R0(objO1);
                        }
                        a0tVar.z(apyVar, bpyVar, (Function0) objO1, null, str != null ? new fw9(str) : null, null, bpyVar2, null, 1, false, false, false, 0.0f, 0.0f, wceVar, 100663296, 0, 7848);
                        Unit unit2 = Unit.a;
                        wceVar.w(false);
                    }
                    qq4 qq4Var = ((bum) w5xVar2.getValue()).b;
                    if (qq4Var == null || z || npmVar.h || ((Boolean) ((nqw) i4mVar.a).getValue()).booleanValue()) {
                        qq4Var = null;
                    }
                    zfx.b.getClass();
                    float f2 = y29.E;
                    int iO = u84.O(f2, wceVar);
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new zhl(Boolean.FALSE);
                        wceVar.R0(objO2);
                    }
                    zhl zhlVar = (zhl) objO2;
                    zhlVar.q0(Boolean.valueOf(qq4Var != null));
                    boolean zF = wceVar.f(iO);
                    Object objO3 = wceVar.o0();
                    if (zF || objO3 == pk5Var) {
                        objO3 = new ng2(iO, (byte) 15);
                        wceVar.R0(objO3);
                    }
                    ipa ipaVarP = bpa.p(1, (Function1) objO3);
                    boolean zF2 = wceVar.f(iO);
                    Object objO4 = wceVar.o0();
                    if (zF2 || objO4 == pk5Var) {
                        objO4 = new ng2(iO, (byte) 14);
                        wceVar.R0(objO4);
                    }
                    j740.c(zhlVar, null, ipaVarP, bpa.t(1, (Function1) objO4), null, szr.K(-1543796730, wceVar, new ggm(qq4Var, aumVar, dpmVar, (byte) 0)), wceVar, 1572870);
                    uhl uhlVarU = hvo.u(zumVar.p, wceVar, 0);
                    gso gsoVar = (gso) ((tum) uhlVarU.getValue()).f.getValue();
                    if (gsoVar == null || z) {
                        gsoVar = null;
                    }
                    if (gsoVar == null) {
                        wceVar.F0(-227428621);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-227428620);
                        boolean zH2 = wceVar.h(uhlVarU) | wceVar.j(zumVar);
                        Object objO5 = wceVar.o0();
                        if (zH2 || objO5 == pk5Var) {
                            objO5 = new agm((Object) zumVar, (Object) uhlVarU, (byte) 1);
                            wceVar.R0(objO5);
                        }
                        ghj.h(gsoVar, (Function1) objO5, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), wceVar, 0);
                        Unit unit3 = Unit.a;
                        wceVar.w(false);
                    }
                    swi.b(((la0) w5xVar4.getValue()).i, false, szr.K(-1334443312, wceVar, new sbe(aumVar, w5xVar4, (byte) 23)), wceVar, 384, 2);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                o500 o500Var = (o500) obj13;
                ptz ptzVar = (ptz) obj12;
                z340 z340Var = (z340) obj11;
                e1i e1iVar = (e1i) obj10;
                Function0 function0 = (Function0) obj9;
                v100 v100Var = (v100) obj8;
                Function1 function2 = (Function1) obj7;
                xxu xxuVar = (xxu) obj6;
                hb1 hb1Var = (hb1) obj5;
                hb1 hb1Var2 = (hb1) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean z2 = o500Var.h;
                    cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, 140.0f, 7);
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    Object objO6 = wceVar2.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new kbx(uhlVar, (byte) 8);
                        wceVar2.R0(objO6);
                    }
                    otz.d(ptzVar, z340Var, e1iVar, function0, v100Var, (Function1) objO6, function2, this.d, xxuVar, hb1Var, hb1Var2, csoVarN, z2, o7lVarD, wceVar2, 1208156160);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ebm(zum zumVar, uhl uhlVar, boolean z, npm npmVar, uhl uhlVar2, ugm ugmVar, uhl uhlVar3, aum aumVar, Function1 function1, i4m i4mVar, dpm dpmVar, uhl uhlVar4) {
        this.c = zumVar;
        this.g = uhlVar;
        this.d = z;
        this.e = npmVar;
        this.h = uhlVar2;
        this.i = ugmVar;
        this.j = uhlVar3;
        this.f = aumVar;
        this.k = function1;
        this.l = i4mVar;
        this.m = dpmVar;
        this.n = uhlVar4;
    }

    public /* synthetic */ ebm(o500 o500Var, ptz ptzVar, z340 z340Var, e1i e1iVar, Function0 function0, v100 v100Var, Function1 function1, boolean z, xxu xxuVar, hb1 hb1Var, hb1 hb1Var2, uhl uhlVar) {
        this.g = o500Var;
        this.h = ptzVar;
        this.e = z340Var;
        this.i = e1iVar;
        this.m = function0;
        this.j = v100Var;
        this.f = function1;
        this.d = z;
        this.k = xxuVar;
        this.l = hb1Var;
        this.c = hb1Var2;
        this.n = uhlVar;
    }
}
