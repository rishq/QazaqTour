package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dk7 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ xok i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk7(xok xokVar, byte b) {
        super(1);
        this.h = b;
        this.i = xokVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                n3z.a((miv) obj, this.i);
                break;
            case 1:
                n3z.a((miv) obj, this.i);
                break;
            case 2:
                n3z.a((miv) obj, this.i);
                break;
            default:
                n3z.a((miv) obj, this.i);
                break;
        }
        return Unit.a;
    }
}
