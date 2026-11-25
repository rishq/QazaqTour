package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dgm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ t1m e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ b4e k;
    public final /* synthetic */ Object l;

    public /* synthetic */ dgm(t1m t1mVar, boolean z, int i, boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, int i2) {
        this.e = t1mVar;
        this.c = z;
        this.h = i;
        this.d = z2;
        this.f = z3;
        this.g = z4;
        this.i = function0;
        this.j = function1;
        this.k = function2;
        this.l = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.l;
        b4e b4eVar = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                vzd.b(this.e, this.c, this.h, this.d, this.f, this.g, (Function0) obj5, (Function0) obj4, (Function0) b4eVar, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                dpm dpmVar = (dpm) obj5;
                npm npmVar = (npm) obj4;
                final Function1 function1 = (Function1) b4eVar;
                final Function2 function2 = (Function2) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new zhl(Boolean.FALSE);
                        wceVar.R0(objO0);
                    }
                    final zhl zhlVar = (zhl) objO0;
                    zhlVar.q0(Boolean.valueOf(((dpmVar.a.k() == f7w.Expanded && this.c) || this.d || npmVar.n.isEditingWaypoint()) ? false : true));
                    final t1m t1mVar = this.e;
                    final boolean z = this.f;
                    final boolean z2 = this.g;
                    final int i = this.h;
                    swi.c(zhlVar, szr.K(-1544852720, wceVar, new y3e() { // from class: frm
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
                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                            rk5 rk5Var2 = (rk5) obj7;
                            int iIntValue2 = ((Integer) obj8).intValue();
                            ((od1) obj6).getClass();
                            final byte b2 = 1;
                            final byte b3 = 0;
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                if (t1mVar == t1m.PreStart || z) {
                                    wceVar2.F0(-2132527242);
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                    int iHashCode = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP = wceVar2.p();
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarF = e78.F(wceVar2, l7lVar);
                                    jk5.j0.getClass();
                                    vuh vuhVar = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar2, x05VarA, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar2, q2qVarP, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar2, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar2, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar2, o7lVarF, wa1Var4);
                                    o7l o7lVarD = phw.w(l7lVar, 3).d(new e0g(jy9.q));
                                    mok mokVarC = rj3.c(jy9.c, false);
                                    int iHashCode2 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP2 = wceVar2.p();
                                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarD);
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, mokVarC, wa1Var);
                                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                                    u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                                    final Function1 function3 = function1;
                                    boolean zH = wceVar2.h(function3);
                                    final Function2 function4 = function2;
                                    boolean zH2 = zH | wceVar2.h(function4);
                                    Object objO1 = wceVar2.o0();
                                    pk5 pk5Var = qk5.a;
                                    if (zH2 || objO1 == pk5Var) {
                                        objO1 = new Function0() { // from class: grm
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b4 = b3;
                                                Function2 function5 = function4;
                                                Function1 function6 = function3;
                                                switch (b4) {
                                                    case 0:
                                                        function6.invoke(a.c(Tooltip.Navigator.TrailConditions.INSTANCE));
                                                        function5.invoke(MapOptionsArgs.InitialTab.BaseMap, Boolean.FALSE);
                                                        break;
                                                    default:
                                                        function6.invoke(a.c(Tooltip.Navigator.TrailConditions.INSTANCE));
                                                        function5.invoke(MapOptionsArgs.InitialTab.Conditions, Boolean.TRUE);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO1);
                                    }
                                    Function0 function0 = (Function0) objO1;
                                    boolean z3 = z2;
                                    int i2 = i;
                                    if (z3) {
                                        wceVar2.F0(-995818160);
                                        float f = xbg.a;
                                        gsv.k.u(function0, null, i2, null, wceVar2, 0, 10);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-995491048);
                                        a0t a0tVar = a0t.j;
                                        boolean zH3 = wceVar2.h(function3) | wceVar2.h(function4);
                                        Object objO2 = wceVar2.o0();
                                        if (zH3 || objO2 == pk5Var) {
                                            objO2 = new Function0() { // from class: grm
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b4 = b2;
                                                    Function2 function5 = function4;
                                                    Function1 function6 = function3;
                                                    switch (b4) {
                                                        case 0:
                                                            function6.invoke(a.c(Tooltip.Navigator.TrailConditions.INSTANCE));
                                                            function5.invoke(MapOptionsArgs.InitialTab.BaseMap, Boolean.FALSE);
                                                            break;
                                                        default:
                                                            function6.invoke(a.c(Tooltip.Navigator.TrailConditions.INSTANCE));
                                                            function5.invoke(MapOptionsArgs.InitialTab.Conditions, Boolean.TRUE);
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO2);
                                        }
                                        a0tVar.Z(function0, (Function0) objO2, null, i2, null, wceVar2, 0);
                                        wceVar2 = wceVar2;
                                        wceVar2.w(false);
                                    }
                                    List listC = a.c(Tooltip.Navigator.TrailConditions.INSTANCE);
                                    zhl zhlVar2 = zhlVar;
                                    q2j.H(listC, zhlVar2.p0() && ((Boolean) ((nqw) zhlVar2.e).getValue()).booleanValue(), ut3.J0(fk3.a.a(l7lVar, jy9.g), 0.0f, 0.0f, 0.0f, 24.0f, 7), wceVar2, 6);
                                    jwo.r(wceVar2, true, true, false);
                                } else {
                                    wceVar2.F0(-2130286190);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dgm(dpm dpmVar, boolean z, boolean z2, npm npmVar, t1m t1mVar, boolean z3, Function1 function1, Function2 function2, boolean z4, int i) {
        this.i = dpmVar;
        this.c = z;
        this.d = z2;
        this.j = npmVar;
        this.e = t1mVar;
        this.f = z3;
        this.k = function1;
        this.l = function2;
        this.g = z4;
        this.h = i;
    }
}
