package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y7b implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ b4e j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ y7b(xq1 xq1Var, to6 to6Var, q3c q3cVar, ks ksVar, vi7 vi7Var, float f, float f2, uhl uhlVar, uhl uhlVar2, uhl uhlVar3) {
        this.f = xq1Var;
        this.g = to6Var;
        this.h = q3cVar;
        this.i = ksVar;
        this.j = vi7Var;
        this.d = f;
        this.e = f2;
        this.c = uhlVar;
        this.k = uhlVar2;
        this.l = uhlVar3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Object obj3 = this.l;
        Object obj4 = this.k;
        b4e b4eVar = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        w5x w5xVar = this.c;
        Object obj8 = this.f;
        switch (b) {
            case 0:
                xq1 xq1Var = (xq1) obj8;
                to6 to6Var = (to6) obj7;
                q3c q3cVar = (q3c) obj6;
                ks ksVar = (ks) obj5;
                vi7 vi7Var = (vi7) b4eVar;
                w5x w5xVar2 = (w5x) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gsv gsvVar = gsv.l;
                    yho yhoVar = (yho) w5xVar.getValue();
                    boolean zJ = wceVar.j(to6Var) | wceVar.h(q3cVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new b6a(to6Var, q3cVar, (byte) 5);
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    uor uorVar = (uor) w5xVar2.getValue();
                    boolean zH = wceVar.h(q3cVar);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new z7b(0, q3cVar, q3c.class, "showLandManagerSelectionSheet", "showLandManagerSelectionSheet()V", 0, (byte) 0);
                        wceVar.R0(objO1);
                    }
                    q0k q0kVarV = cm60.v(xq1Var, yhoVar, function1, uorVar, (Function0) ((dfh) objO1), wceVar, 0);
                    boolean zH2 = wceVar.h(q3cVar);
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new z7b(0, q3cVar, q3c.class, "collapseAppliedOverlays", "collapseAppliedOverlays()V", 0, (byte) 1);
                        wceVar.R0(objO2);
                    }
                    dfh dfhVar = (dfh) objO2;
                    boolean zH3 = wceVar.h(ksVar);
                    Object objO3 = wceVar.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new jq(ksVar, (byte) 6);
                        wceVar.R0(objO3);
                    }
                    o7l o7lVarS = vbh.S(l7lVar, (y3e) objO3);
                    Function0 function0 = (Function0) dfhVar;
                    boolean zH4 = wceVar.h(vi7Var);
                    Object objO4 = wceVar.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new b6a(vi7Var, uhlVar, (byte) 6);
                        wceVar.R0(objO4);
                    }
                    gsvVar.w(q0kVarV, function0, ksVar, o7lVarS, (Function1) objO4, new fp9(this.d), this.e, wceVar, 12582912, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                gh5 gh5Var = (gh5) obj8;
                Function1 function2 = (Function1) obj7;
                Function1 function3 = (Function1) obj6;
                Function1 function4 = (Function1) obj5;
                Function0 function5 = (Function0) b4eVar;
                o7l o7lVar = (o7l) obj4;
                Function0 function6 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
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
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    gh5Var.invoke(wceVar2, 0);
                    i5z i5zVar = (i5z) w5xVar.getValue();
                    if (i5zVar == null) {
                        wceVar2.F0(918464905);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(918464906);
                        boolean zH5 = wceVar2.h(function4);
                        Object objO5 = wceVar2.o0();
                        if (zH5 || objO5 == pk5Var) {
                            objO5 = new s80(function6, function4, (byte) 5);
                            wceVar2.R0(objO5);
                        }
                        c4z.a(i5zVar, function2, function3, (Function1) objO5, function5, o7lVar, this.d, this.e, wceVar2, 25008);
                        wceVar2.w(false);
                    }
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ y7b(gh5 gh5Var, uhl uhlVar, Function1 function1, Function1 function2, Function1 function3, Function0 function0, o7l o7lVar, float f, float f2, Function0 function4) {
        this.f = gh5Var;
        this.c = uhlVar;
        this.g = function1;
        this.h = function2;
        this.i = function3;
        this.j = function0;
        this.k = o7lVar;
        this.d = f;
        this.e = f2;
        this.l = function4;
    }
}
