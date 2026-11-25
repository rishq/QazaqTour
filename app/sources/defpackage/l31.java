package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l31 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jdq i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l31(jdq jdqVar, byte b) {
        super(1);
        this.h = b;
        this.i = jdqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        jdq jdqVar = this.i;
        switch (b) {
            case 0:
                ((idq) obj).h(jdqVar, 0, 0, 0.0f);
                break;
            case 1:
                ((idq) obj).r(jdqVar, 0, 0, 0.0f);
                break;
            case 2:
                ((idq) obj).h(jdqVar, 0, 0, 0.0f);
                break;
            case 3:
                ((idq) obj).h(jdqVar, 0, 0, 0.0f);
                break;
            default:
                idq idqVar = (idq) obj;
                idqVar.getClass();
                idqVar.r(jdqVar, 0, 0, 0.0f);
                break;
        }
        return Unit.a;
    }
}
