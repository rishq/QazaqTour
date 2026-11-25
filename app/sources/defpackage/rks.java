package defpackage;

import com.alltrails.alltrails.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rks implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ p73 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;

    public /* synthetic */ rks(h4k h4kVar, ks ksVar, Function0 function0, a2k a2kVar, uhl uhlVar, o5f o5fVar, n5f n5fVar, hqw hqwVar, u1o u1oVar, Function1 function1, f6f f6fVar, Function2 function2) {
        this.e = h4kVar;
        this.f = ksVar;
        this.d = function0;
        this.g = a2kVar;
        this.h = uhlVar;
        this.i = o5fVar;
        this.j = n5fVar;
        this.k = hqwVar;
        this.l = u1oVar;
        this.c = function1;
        this.m = f6fVar;
        this.n = function2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x02e6  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b;
        boolean z;
        String str;
        byte b2 = this.b;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Function0 function0 = this.d;
        Object obj7 = this.j;
        Object obj8 = this.i;
        Object obj9 = this.h;
        Object obj10 = this.g;
        Object obj11 = this.f;
        p73 p73Var = this.e;
        switch (b2) {
            case 0:
                final h4k h4kVar = (h4k) p73Var;
                final ks ksVar = (ks) obj11;
                final a2k a2kVar = (a2k) obj10;
                uhl uhlVar = (uhl) obj9;
                final o5f o5fVar = (o5f) obj8;
                final n5f n5fVar = (n5f) obj7;
                final hqw hqwVar = (hqw) obj6;
                final u1o u1oVar = (u1o) obj5;
                final f6f f6fVar = (f6f) obj4;
                final Function2 function2 = (Function2) b4eVar;
                final ik3 ik3Var = (ik3) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(ik3Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    chg chgVar = chg.d;
                    boolean z2 = ((Boolean) uhlVar.getValue()).booleanValue() && h4kVar.m != f7w.Hidden;
                    h6f h6fVar = h4kVar.f ? h6f.HeatmapInfo : h6f.Menu;
                    o7l o7lVarT = e78.T(l7l.b, "MapLayerMenu.SheetContainer");
                    boolean zJ = wceVar.j(h4kVar) | wceVar.h(function0) | wceVar.j(a2kVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        b = 1;
                        objO0 = new wrr(h4kVar, function0, a2kVar, (byte) 1);
                        wceVar.R0(objO0);
                    } else {
                        b = 1;
                    }
                    gh5 gh5VarK = szr.K(626014463, wceVar, new ds(ksVar, b));
                    final Function1 function1 = this.c;
                    chgVar.k(z2, ksVar, h6fVar, (Function0) objO0, o7lVarT, gh5VarK, null, null, null, null, null, szr.K(-676308479, wceVar, new a4e() { // from class: sks
                        @Override // defpackage.a4e
                        public final Object invoke(Object obj12, Object obj13, Object obj14, Object obj15) {
                            int i;
                            bs bsVar = (bs) obj12;
                            h6f h6fVar2 = (h6f) obj13;
                            rk5 rk5Var2 = (rk5) obj14;
                            int iIntValue2 = ((Integer) obj15).intValue();
                            bsVar.getClass();
                            h6fVar2.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                i = ((iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(bsVar) : ((wce) rk5Var2).j(bsVar) ? 4 : 2) | iIntValue2;
                            } else {
                                i = iIntValue2;
                            }
                            if ((iIntValue2 & 48) == 0) {
                                i |= ((wce) rk5Var2).f(h6fVar2.ordinal()) ? 32 : 16;
                            }
                            int i2 = i;
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                                bsVar.d(new m9v(0.5f), new fp9((ik3Var.b() * 0.9f) - uks.a), null, null, szr.K(729699347, wceVar2, new qz5(h6fVar2, a2kVar, h4kVar, o5fVar, n5fVar, hqwVar, u1oVar, function1, f6fVar, function2, ksVar)), wceVar2, 24582 | ((i2 << 15) & 458752), 12);
                                bsVar.b(new m9v(0.9f), nh60.c, wceVar2, ((i2 << 9) & 7168) | 390);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 221184, 1984);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                nyr nyrVar = (nyr) p73Var;
                myr myrVar = (myr) obj11;
                wbq wbqVar = (wbq) obj10;
                Function1 function3 = (Function1) obj9;
                prt prtVar = (prt) obj8;
                Function1 function4 = (Function1) obj7;
                Function0 function5 = (Function0) obj6;
                ib30 ib30Var = (ib30) obj5;
                Function1 function6 = (Function1) obj4;
                Function1 function7 = (Function1) b4eVar;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    List list = nyrVar.d;
                    Function1 function8 = this.c;
                    boolean zH = wceVar2.h(function8) | wceVar2.j(nyrVar);
                    Object objO1 = wceVar2.o0();
                    Continuation continuation = null;
                    if (zH || objO1 == pk5Var) {
                        objO1 = new cbq(function8, nyrVar, continuation, (byte) 29);
                        wceVar2.R0(objO1);
                    }
                    isg.k(wceVar2, list, (Function2) objO1);
                    Unit unit = Unit.a;
                    boolean zJ2 = wceVar2.j(myrVar);
                    Object objO2 = wceVar2.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new sno(myrVar, continuation, (byte) 16);
                        wceVar2.R0(objO2);
                    }
                    isg.k(wceVar2, unit, (Function2) objO2);
                    boolean zH2 = wceVar2.h(wbqVar) | wceVar2.h(function3);
                    Object objO3 = wceVar2.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new jit(wbqVar, function3, null, (byte) 0);
                        wceVar2.R0(objO3);
                    }
                    isg.k(wceVar2, unit, (Function2) objO3);
                    kmd kmdVar = (kmd) wceVar2.n(lm5.i);
                    boolean zJ3 = wceVar2.j(kmdVar);
                    Object objO4 = wceVar2.o0();
                    if (zJ3 || objO4 == pk5Var) {
                        objO4 = new w8r(kmdVar, (byte) 19);
                        wceVar2.R0(objO4);
                    }
                    Function0 function9 = (Function0) objO4;
                    wceVar2.F0(-1063671587);
                    tfg tfgVar = ((pht) prtVar.p.getValue()).a;
                    int iA = rjk.a(jz4.q(10, tfgVar));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    Iterator it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        xe9 xe9Var = (xe9) next;
                        linkedHashMap.put(next, new jl4(uq50.d0(wceVar2, xe9Var.getTextRes()), xe9Var.getIconSource()));
                        it = it;
                        function3 = function3;
                    }
                    Function1 function10 = function3;
                    wceVar2.w(false);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    boolean zH3 = wceVar2.h(function4) | wceVar2.h(function0);
                    Object objO5 = wceVar2.o0();
                    if (zH3 || objO5 == pk5Var) {
                        objO5 = new p07(function4, function0, (byte) 7);
                        wceVar2.R0(objO5);
                    }
                    zfx.b.getClass();
                    float f = y29.G;
                    lwi.x(0, wceVar2, ut3.J0(l7lVar, f, 0.0f, f, 0.0f, 10), (Function0) objO5);
                    float f2 = y29.E;
                    o7l o7lVarB = phd.b(1.0f, ut3.J0(l7lVar, f, 0.0f, f, f2, 2), true);
                    boolean zH4 = wceVar2.h(prtVar) | wceVar2.j(nyrVar) | wceVar2.h(function9) | wceVar2.j(myrVar) | wceVar2.h(function8) | wceVar2.h(function4) | wceVar2.h(function5) | wceVar2.h(wbqVar) | wceVar2.h(function10) | wceVar2.j(ib30Var) | wceVar2.h(function6) | wceVar2.j(linkedHashMap);
                    Object objO6 = wceVar2.o0();
                    if (zH4 || objO6 == pk5Var) {
                        objO6 = new hit(prtVar, nyrVar, function9, myrVar, function8, function4, function5, wbqVar, function10, ib30Var, function6, linkedHashMap);
                        wceVar2.R0(objO6);
                    }
                    p45.d(o7lVarB, null, null, null, null, null, false, null, (Function1) objO6, wceVar2, 0, 510);
                    e78.d(wceVar2, phw.n(l7lVar, f2));
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarC = u2j.C(ut3.J0(phw.e(l7lVar, 1.0f), f, 0.0f, f, y29.H, 2), "review_sheet_submit_button", wceVar2);
                    bpy bpyVar = new bpy(R.string.review_compose_step_button_submit);
                    if (prtVar.d()) {
                        oit oitVar = prtVar.b;
                        if (oitVar.c == null && oitVar.d.isEmpty() && (((str = oitVar.e) == null || str.length() == 0) && oitVar.f.isEmpty() && oitVar.k.isEmpty() && oitVar.p == null && oitVar.b().isEmpty())) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    boolean zH5 = wceVar2.h(function9) | wceVar2.h(function7);
                    Object objO7 = wceVar2.o0();
                    if (zH5 || objO7 == pk5Var) {
                        objO7 = new p07(function9, function7, (byte) 8);
                        wceVar2.R0(objO7);
                    }
                    jy9Var.E(bpyVar, null, (Function0) objO7, o7lVarC, null, z, false, null, null, 0, 0, wceVar2, 48, 4048);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rks(nyr nyrVar, Function1 function1, myr myrVar, wbq wbqVar, Function1 function2, prt prtVar, Function1 function3, Function0 function0, Function0 function4, ib30 ib30Var, Function1 function5, Function1 function6) {
        this.e = nyrVar;
        this.c = function1;
        this.f = myrVar;
        this.g = wbqVar;
        this.h = function2;
        this.i = prtVar;
        this.j = function3;
        this.d = function0;
        this.k = function4;
        this.l = ib30Var;
        this.m = function5;
        this.n = function6;
    }
}
