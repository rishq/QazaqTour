package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l7m implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;
    public final /* synthetic */ a9m d;

    public /* synthetic */ l7m(NavigatorComposeFragment navigatorComposeFragment, a9m a9mVar, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
        this.d = a9mVar;
    }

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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b;
        byte b2 = this.b;
        pk5 pk5Var = qk5.a;
        a9m a9mVar = this.d;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        switch (b2) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    navigatorComposeFragment.Z(a9mVar, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.i0(a9mVar, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.i0(a9mVar, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    dol dolVar = navigatorComposeFragment.O1;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    Object objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new i1m((byte) 3);
                        wceVar2.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new i1m((byte) 4);
                        wceVar2.R0(objO1);
                    }
                    Function1 function2 = (Function1) objO1;
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new i1m((byte) 5);
                        wceVar2.R0(objO2);
                    }
                    Function1 function3 = (Function1) objO2;
                    Object objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new i1m((byte) 6);
                        wceVar2.R0(objO3);
                    }
                    Function1 function4 = (Function1) objO3;
                    boolean zJ = wceVar2.j(navigatorComposeFragment);
                    Object objO4 = wceVar2.o0();
                    if (zJ || objO4 == pk5Var) {
                        objO4 = new v5k((Object) navigatorComposeFragment, (Object) a9mVar, (byte) 28);
                        wceVar2.R0(objO4);
                    }
                    p45.i(dolVar, "route-navigator", o7lVarD, null, function1, function2, function3, function4, (Function1) objO4, wceVar2, 115016112, 536);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    final NavigatorComposeFragment navigatorComposeFragment2 = this.c;
                    uhl uhlVarU = hvo.u(navigatorComposeFragment2.r0().g.d, wceVar3, 0);
                    uhl uhlVarU2 = hvo.u(navigatorComposeFragment2.r0().h.g, wceVar3, 0);
                    uhl uhlVarU3 = hvo.u(navigatorComposeFragment2.r0().h.e, wceVar3, 0);
                    ugm ugmVarS0 = navigatorComposeFragment2.s0();
                    ofm ofmVarO0 = navigatorComposeFragment2.o0();
                    aum aumVarT0 = navigatorComposeFragment2.t0();
                    ipo ipoVarV0 = navigatorComposeFragment2.v0();
                    du20 du20Var = (du20) uhlVarU.getValue();
                    gso gsoVar = ((qv20) uhlVarU3.getValue()).j;
                    wr20 wr20Var = (wr20) uhlVarU2.getValue();
                    a aVarR0 = navigatorComposeFragment2.r0();
                    s6m s6mVarL0 = navigatorComposeFragment2.l0();
                    dsm dsmVar = (dsm) navigatorComposeFragment2.T1.getValue();
                    gyi gyiVarP0 = navigatorComposeFragment2.p0();
                    erq erqVarW0 = navigatorComposeFragment2.w0();
                    boq boqVar = (boq) navigatorComposeFragment2.E1.getValue();
                    q5z q5zVar = (q5z) navigatorComposeFragment2.C1.getValue();
                    djm djmVar = (djm) navigatorComposeFragment2.U1.getValue();
                    boolean zJ2 = wceVar3.j(navigatorComposeFragment2);
                    Object objO5 = wceVar3.o0();
                    if (zJ2 || objO5 == pk5Var) {
                        objO5 = new j7m(navigatorComposeFragment2, (byte) 16);
                        wceVar3.R0(objO5);
                    }
                    Function1 function5 = (Function1) objO5;
                    boolean zJ3 = wceVar3.j(navigatorComposeFragment2);
                    Object objO6 = wceVar3.o0();
                    if (zJ3 || objO6 == pk5Var) {
                        eej eejVar = new eej(0, navigatorComposeFragment2, NavigatorComposeFragment.class, "downloadClicked", "downloadClicked()V", 0, (byte) 20);
                        wceVar3.R0(eejVar);
                        objO6 = eejVar;
                    }
                    Function0 function0 = (Function0) ((dfh) objO6);
                    boolean zJ4 = wceVar3.j(navigatorComposeFragment2);
                    Object objO7 = wceVar3.o0();
                    if (zJ4 || objO7 == pk5Var) {
                        objO7 = new j7m(navigatorComposeFragment2, (byte) 17);
                        wceVar3.R0(objO7);
                    }
                    Function1 function6 = (Function1) objO7;
                    nd10 nd10Var = navigatorComposeFragment2.y;
                    if (nd10Var == null) {
                        Intrinsics.l("unsupportedMapLayerCubit");
                        throw null;
                    }
                    zum zumVarU0 = navigatorComposeFragment2.u0();
                    s7f s7fVarN0 = navigatorComposeFragment2.n0();
                    gh5 gh5VarK = szr.K(-831995207, wceVar3, new k7m(navigatorComposeFragment2, (byte) 24));
                    List list = ipo.E1;
                    DateTimeFormatter dateTimeFormatter = gyi.y;
                    int i = q5z.q;
                    omm.a(ugmVarS0, ofmVarO0, aumVarT0, ipoVarV0, du20Var, gsoVar, wr20Var, aVarR0, s6mVarL0, dsmVar, gyiVarP0, erqVarW0, boqVar, q5zVar, djmVar, this.d, function5, function0, function6, nd10Var, zumVarU0, s7fVarN0, gh5VarK, wceVar3, 1207964160);
                    uhl uhlVarU4 = hvo.u(navigatorComposeFragment2.t0().q.e, wceVar3, 0);
                    k330 k330Var = (k330) ((nqw) navigatorComposeFragment2.b).getValue();
                    if (k330Var == null) {
                        wceVar3.F0(293645113);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(293645114);
                        Object objO8 = wceVar3.o0();
                        if (objO8 == pk5Var) {
                            b = 1;
                            objO8 = new m4m((byte) 1);
                            wceVar3.R0(objO8);
                        } else {
                            b = 1;
                        }
                        waj.x((Function0) objO8, new vd9(39, 0), false, szr.K(-775616332, wceVar3, new k4m(k330Var, navigatorComposeFragment2, b)), wceVar3, 3510, 0);
                        wceVar3.w(false);
                    }
                    blv blvVar = (blv) navigatorComposeFragment2.J1.getValue();
                    vjv vjvVar = (vjv) navigatorComposeFragment2.K1.getValue();
                    nz5 nz5Var = (nz5) navigatorComposeFragment2.L1.getValue();
                    boolean z = ((ab9) uhlVarU4.getValue()).c;
                    boolean zJ5 = wceVar3.j(navigatorComposeFragment2);
                    Object objO9 = wceVar3.o0();
                    if (zJ5 || objO9 == pk5Var) {
                        final byte b3 = 1;
                        objO9 = new Function0() { // from class: o7m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                NavigatorComposeFragment navigatorComposeFragment3 = navigatorComposeFragment2;
                                switch (b4) {
                                    case 0:
                                        navigatorComposeFragment3.t0().R(ta9.b);
                                        break;
                                    default:
                                        navigatorComposeFragment3.t0().R(sa9.b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar3.R0(objO9);
                    }
                    Function0 function7 = (Function0) objO9;
                    boolean zJ6 = wceVar3.j(navigatorComposeFragment2);
                    Object objO10 = wceVar3.o0();
                    if (zJ6 || objO10 == pk5Var) {
                        hsk hskVar = new hsk(1, navigatorComposeFragment2, NavigatorComposeFragment.class, "handleDeviceConnectionMessage", "handleDeviceConnectionMessage(Lcom/qazaqtour/navigator/statecontainer/DeviceIntegrationMessage;)V", 0, (byte) 7);
                        wceVar3.R0(hskVar);
                        objO10 = hskVar;
                    }
                    Function1 function8 = (Function1) ((dfh) objO10);
                    boolean zJ7 = wceVar3.j(navigatorComposeFragment2);
                    Object objO11 = wceVar3.o0();
                    if (zJ7 || objO11 == pk5Var) {
                        final byte b4 = 0;
                        objO11 = new Function0() { // from class: o7m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                NavigatorComposeFragment navigatorComposeFragment3 = navigatorComposeFragment2;
                                switch (b5) {
                                    case 0:
                                        navigatorComposeFragment3.t0().R(ta9.b);
                                        break;
                                    default:
                                        navigatorComposeFragment3.t0().R(sa9.b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar3.R0(objO11);
                    }
                    Function0 function9 = (Function0) objO11;
                    boolean zJ8 = wceVar3.j(navigatorComposeFragment2);
                    Object objO12 = wceVar3.o0();
                    if (zJ8 || objO12 == pk5Var) {
                        objO12 = new j7m(navigatorComposeFragment2, (byte) 18);
                        wceVar3.R0(objO12);
                    }
                    p2j.i(blvVar, vjvVar, nz5Var, z, function7, function8, function9, (Function1) objO12, wceVar3, 584);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.Z(a9mVar, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ l7m(NavigatorComposeFragment navigatorComposeFragment, a9m a9mVar, int i, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
        this.d = a9mVar;
    }
}
