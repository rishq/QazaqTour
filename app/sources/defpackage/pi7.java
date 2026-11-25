package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pi7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ pi7(boolean z, nf5 nf5Var, viz vizVar, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, boolean z4, pm9 pm9Var, Function0 function3, o7l o7lVar, int i) {
        this.c = z;
        this.g = nf5Var;
        this.h = vizVar;
        this.d = z2;
        this.e = z3;
        this.i = function0;
        this.j = function1;
        this.k = function2;
        this.f = z4;
        this.l = pm9Var;
        this.m = function3;
        this.n = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.j;
        Object obj8 = this.i;
        Object obj9 = this.h;
        Object obj10 = this.g;
        switch (b) {
            case 0:
                final w5x w5xVar = (w5x) obj10;
                final w5x w5xVar2 = (w5x) obj9;
                final lf7 lf7Var = (lf7) obj7;
                final ejo ejoVar = (ejo) obj6;
                final vh7 vh7Var = (vh7) obj5;
                final uad uadVar = (uad) obj4;
                final xq1 xq1Var = (xq1) obj3;
                final w5x w5xVar3 = (w5x) obj8;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ipa ipaVarF = bpa.f(null, 3);
                    w1b w1bVarG = bpa.g(null, 3);
                    final boolean z = this.d;
                    final boolean z2 = this.e;
                    final boolean z3 = this.f;
                    j740.g(this.c, null, ipaVarF, w1bVarG, null, szr.K(389711069, wceVar, new y3e() { // from class: qi7
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                            rk5 rk5Var2 = (rk5) obj12;
                            int iIntValue2 = ((Integer) obj13).intValue();
                            ((od1) obj11).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                guj gujVar = (guj) w5xVar3.getValue();
                                adv advVar = (adv) w5xVar.getValue();
                                tcv tcvVar = (tcv) w5xVar2.getValue();
                                lf7 lf7Var2 = lf7Var;
                                boolean zH = wceVar2.h(lf7Var2);
                                Object objO0 = wceVar2.o0();
                                pk5 pk5Var = qk5.a;
                                if (zH || objO0 == pk5Var) {
                                    h87 h87Var = new h87(0, lf7Var2, lf7.class, "onCloseClick", "onCloseClick()V", 0, (byte) 28);
                                    wceVar2.R0(h87Var);
                                    objO0 = h87Var;
                                }
                                dfh dfhVar = (dfh) objO0;
                                boolean zH2 = wceVar2.h(lf7Var2);
                                Object objO1 = wceVar2.o0();
                                if (zH2 || objO1 == pk5Var) {
                                    h87 h87Var2 = new h87(0, lf7Var2, lf7.class, "undo", "undo()V", 0, (byte) 29);
                                    wceVar2.R0(h87Var2);
                                    objO1 = h87Var2;
                                }
                                dfh dfhVar2 = (dfh) objO1;
                                boolean zH3 = wceVar2.h(lf7Var2);
                                Object objO2 = wceVar2.o0();
                                if (zH3 || objO2 == pk5Var) {
                                    ui7 ui7Var = new ui7(0, lf7Var2, lf7.class, "redo", "redo()V", 0, (byte) 0);
                                    wceVar2.R0(ui7Var);
                                    objO2 = ui7Var;
                                }
                                dfh dfhVar3 = (dfh) objO2;
                                boolean zH4 = wceVar2.h(lf7Var2);
                                Object objO3 = wceVar2.o0();
                                if (zH4 || objO3 == pk5Var) {
                                    ui7 ui7Var2 = new ui7(0, lf7Var2, lf7.class, "onRecenterClick", "onRecenterClick()V", 0, (byte) 1);
                                    wceVar2.R0(ui7Var2);
                                    objO3 = ui7Var2;
                                }
                                dfh dfhVar4 = (dfh) objO3;
                                boolean zH5 = wceVar2.h(lf7Var2);
                                Object objO4 = wceVar2.o0();
                                if (zH5 || objO4 == pk5Var) {
                                    ui7 ui7Var3 = new ui7(0, lf7Var2, lf7.class, "onSearchIconClick", "onSearchIconClick()V", 0, (byte) 2);
                                    wceVar2.R0(ui7Var3);
                                    objO4 = ui7Var3;
                                }
                                dfh dfhVar5 = (dfh) objO4;
                                boolean zH6 = wceVar2.h(lf7Var2);
                                Object objO5 = wceVar2.o0();
                                if (zH6 || objO5 == pk5Var) {
                                    objO5 = new ui7(0, lf7Var2, lf7.class, "onLayerMenuClick", "onLayerMenuClick()V", 0, (byte) 3);
                                    wceVar2.R0(objO5);
                                }
                                dfh dfhVar6 = (dfh) objO5;
                                int iU = gfj.U(ejoVar.a);
                                boolean zH7 = wceVar2.h(lf7Var2);
                                Object objO6 = wceVar2.o0();
                                if (zH7 || objO6 == pk5Var) {
                                    ft4 ft4Var = new ft4(1, lf7Var2, lf7.class, "onSegmentClick", "onSegmentClick-KlXFhCA(J)V", 0, (byte) 28);
                                    wceVar2.R0(ft4Var);
                                    objO6 = ft4Var;
                                }
                                dfh dfhVar7 = (dfh) objO6;
                                boolean zH8 = wceVar2.h(lf7Var2);
                                Object objO7 = wceVar2.o0();
                                if (zH8 || objO7 == pk5Var) {
                                    ui7 ui7Var4 = new ui7(0, lf7Var2, lf7.class, "onAddSegmentClick", "onAddSegmentClick()V", 0, (byte) 4);
                                    wceVar2.R0(ui7Var4);
                                    objO7 = ui7Var4;
                                }
                                dfh dfhVar8 = (dfh) objO7;
                                Function0 function0 = (Function0) dfhVar;
                                uad uadVar2 = uadVar;
                                boolean zJ = wceVar2.j(uadVar2);
                                Object objO8 = wceVar2.o0();
                                if (zJ || objO8 == pk5Var) {
                                    objO8 = new yx6(uadVar2, (byte) 1);
                                    wceVar2.R0(objO8);
                                }
                                d3j.b(gujVar, iU, z, z2, vh7Var, advVar, tcvVar, function0, (Function0) objO8, (Function0) dfhVar2, (Function0) dfhVar3, (Function0) dfhVar4, (Function0) dfhVar5, (Function0) dfhVar6, (Function1) dfhVar7, (Function0) dfhVar8, z3, xq1Var, wceVar2, 0);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 200064, 18);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                shz.i(this.c, (nf5) obj10, (viz) obj9, this.d, this.e, (Function0) obj8, (Function0) obj7, (Function0) obj6, this.f, (pm9) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pi7(boolean z, w5x w5xVar, w5x w5xVar2, lf7 lf7Var, ejo ejoVar, boolean z2, boolean z3, vh7 vh7Var, uad uadVar, boolean z4, xq1 xq1Var, w5x w5xVar3) {
        this.c = z;
        this.g = w5xVar;
        this.h = w5xVar2;
        this.j = lf7Var;
        this.k = ejoVar;
        this.d = z2;
        this.e = z3;
        this.l = vh7Var;
        this.m = uadVar;
        this.f = z4;
        this.n = xq1Var;
        this.i = w5xVar3;
    }
}
