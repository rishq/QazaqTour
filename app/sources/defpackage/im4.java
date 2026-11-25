package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class im4 extends unh implements Function2 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ xje i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im4(xje xjeVar) {
        super(2);
        this.i = xjeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        xje xjeVar = this.i;
        switch (b) {
            case 0:
                nth nthVar = (nth) obj;
                nthVar.getClass();
                ((ntw) obj2).getClass();
                nthVar.o(xjeVar);
                break;
            default:
                ((Number) obj2).intValue();
                xjeVar.a((rk5) obj, 9);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im4(xje xjeVar, int i) {
        super(2);
        this.i = xjeVar;
    }
}
