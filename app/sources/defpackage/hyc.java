package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hyc extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ntw i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hyc(ntw ntwVar, byte b) {
        super(2);
        this.h = b;
        this.i = ntwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        ntw ntwVar = this.i;
        switch (b) {
            case 0:
                nth nthVar = (nth) obj;
                nthVar.getClass();
                ((ntw) obj2).getClass();
                nthVar.o(ntwVar);
                break;
            case 1:
                nth nthVar2 = (nth) obj;
                nthVar2.getClass();
                ((ntw) obj2).getClass();
                nthVar2.o(ntwVar);
                break;
            case 2:
                nth nthVar3 = (nth) obj;
                nthVar3.getClass();
                ((ntw) obj2).getClass();
                nthVar3.o(ntwVar);
                break;
            default:
                nth nthVar4 = (nth) obj;
                nthVar4.getClass();
                ((ntw) obj2).getClass();
                nthVar4.o(ntwVar);
                break;
        }
        return Unit.a;
    }
}
