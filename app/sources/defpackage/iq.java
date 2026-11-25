package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iq implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lav c;

    public /* synthetic */ iq(lav lavVar, byte b) {
        this.b = b;
        this.c = lavVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        lav lavVar = this.c;
        rdt rdtVar = (rdt) obj;
        switch (b) {
            case 0:
                rdtVar.getClass();
                rdtVar.c(lavVar.a);
                break;
            default:
                rdtVar.getClass();
                rdtVar.c(lavVar.b);
                break;
        }
        return Unit.a;
    }
}
