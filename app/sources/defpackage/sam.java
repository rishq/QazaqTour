package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sam implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ aum c;
    public final /* synthetic */ t6m d;

    public /* synthetic */ sam(t6m t6mVar, aum aumVar) {
        this.d = t6mVar;
        this.c = aumVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        t6m t6mVar = this.d;
        aum aumVar = this.c;
        switch (b) {
            case 0:
                ((s6m) t6mVar).e.B6(pyl.b);
                aumVar.R(x3m.b);
                break;
            default:
                hpl hplVar = aumVar.C;
                hplVar.getClass();
                hplVar.a(om0.StartNavigating);
                mxt mxtVar = hplVar.b;
                dpl dplVar = (dpl) mxtVar.b;
                ((duy) ((g4y) mxtVar.d)).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                v0s v0sVar = dplVar.b;
                dgh[] dghVarArr = dpl.d;
                v0sVar.setValue(dplVar, dghVarArr[0], Boolean.FALSE);
                dplVar.c.setValue(dplVar, dghVarArr[1], Long.valueOf(jCurrentTimeMillis));
                hplVar.e.m(null, epl.a);
                ((s6m) t6mVar).f();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sam(aum aumVar, t6m t6mVar) {
        this.c = aumVar;
        this.d = t6mVar;
    }
}
