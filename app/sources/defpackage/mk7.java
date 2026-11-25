package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mk7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ mk7(npm npmVar, dpm dpmVar, t1m t1mVar, boolean z, boolean z2, boolean z3, t6m t6mVar) {
        this.f = npmVar;
        this.g = dpmVar;
        this.h = t1mVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.i = t6mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                w5x w5xVar = (w5x) obj6;
                yho yhoVar = (yho) obj5;
                Function1 function1 = (Function1) obj4;
                lf7 lf7Var = (lf7) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z = this.d;
                    yho yhoVar2 = z ? yhoVar : null;
                    boolean z2 = this.c && z;
                    boolean zH = wceVar.h(lf7Var);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        vi7 vi7Var = new vi7(1, lf7Var, lf7.class, "onQuickActionMenuCtaClick", "onQuickActionMenuCtaClick-k-4lQ0M(J)V", 0, (byte) 5);
                        wceVar.R0(vi7Var);
                        objO0 = vi7Var;
                    }
                    Function1 function2 = (Function1) ((dfh) objO0);
                    boolean zH2 = wceVar.h(lf7Var);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new vi7(1, lf7Var, lf7.class, "onQuickActionMenuCtaPositioned", "onQuickActionMenuCtaPositioned-k-4lQ0M(J)V", 0, (byte) 6);
                        wceVar.R0(objO1);
                    }
                    Function1 function3 = (Function1) ((dfh) objO1);
                    boolean zH3 = wceVar.h(lf7Var);
                    Object objO2 = wceVar.o0();
                    if (zH3 || objO2 == pk5Var) {
                        ui7 ui7Var = new ui7(0, lf7Var, lf7.class, "onQuickActionMenuCtaAnimationComplete", "onQuickActionMenuCtaAnimationComplete()V", 0, (byte) 18);
                        wceVar.R0(ui7Var);
                        objO2 = ui7Var;
                    }
                    Function0 function0 = (Function0) ((dfh) objO2);
                    boolean zH4 = wceVar.h(lf7Var);
                    Object objO3 = wceVar.o0();
                    if (zH4 || objO3 == pk5Var) {
                        vi7 vi7Var2 = new vi7(1, lf7Var, lf7.class, "onPathDrawToggleSelect", "onPathDrawToggleSelect(I)V", 0, (byte) 7);
                        wceVar.R0(vi7Var2);
                        objO3 = vi7Var2;
                    }
                    Function1 function4 = (Function1) ((dfh) objO3);
                    boolean zH5 = wceVar.h(lf7Var);
                    Object objO4 = wceVar.o0();
                    if (zH5 || objO4 == pk5Var) {
                        vi7 vi7Var3 = new vi7(1, lf7Var, lf7.class, "onSmartDrawToggleCheckedChange", "onSmartDrawToggleCheckedChange(Z)V", 0, (byte) 8);
                        wceVar.R0(vi7Var3);
                        objO4 = vi7Var3;
                    }
                    nn1.r(w5xVar, yhoVar2, z2, this.e, function1, function2, function3, function0, function4, (Function1) ((dfh) objO4), null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                npm npmVar = (npm) obj6;
                dpm dpmVar = (dpm) obj5;
                t1m t1mVar = (t1m) obj4;
                t6m t6mVar = (t6m) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    j740.b(y05.a, irm.b(npmVar, dpmVar.a.k(), t1mVar, this.c, this.d, this.e), phw.t(l7l.b, 36.0f, 0.0f, 2), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1018024584, wceVar2, new ggm(npmVar, dpmVar, t6mVar)), wceVar2, 1600896, 16);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mk7(w5x w5xVar, yho yhoVar, boolean z, boolean z2, boolean z3, Function1 function1, lf7 lf7Var) {
        this.f = w5xVar;
        this.g = yhoVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.h = function1;
        this.i = lf7Var;
    }
}
