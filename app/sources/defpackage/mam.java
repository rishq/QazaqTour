package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mam implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aum c;

    public /* synthetic */ mam(aum aumVar, byte b) {
        this.b = b;
        this.c = aumVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        aum aumVar = this.c;
        switch (b) {
            case 0:
                gzt gztVar = (gzt) obj;
                gztVar.getClass();
                aumVar.R(new d4m(gztVar));
                break;
            case 1:
                aumVar.R(new s53(((Boolean) obj).booleanValue()));
                break;
            case 2:
                swq swqVar = (swq) obj;
                swqVar.getClass();
                aumVar.R(new c4m(swqVar));
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                hpl hplVar = aumVar.C;
                hplVar.getClass();
                hplVar.a(zBooleanValue ? om0.ViewMap : om0.Dismiss);
                mxt mxtVar = hplVar.b;
                dpl dplVar = (dpl) mxtVar.b;
                ((duy) ((g4y) mxtVar.d)).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                v0s v0sVar = dplVar.b;
                dgh[] dghVarArr = dpl.d;
                v0sVar.setValue(dplVar, dghVarArr[0], Boolean.FALSE);
                dplVar.c.setValue(dplVar, dghVarArr[1], Long.valueOf(jCurrentTimeMillis));
                hplVar.e.m(null, epl.a);
                break;
            default:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                if (qn10Var instanceof pn10) {
                    aumVar.R(da0.b);
                }
                break;
        }
        return Unit.a;
    }
}
