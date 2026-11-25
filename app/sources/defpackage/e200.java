package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e200 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ goz c;
    public final /* synthetic */ jrq d;

    public /* synthetic */ e200(goz gozVar, jrq jrqVar, byte b) {
        this.b = b;
        this.c = gozVar;
        this.d = jrqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        boolean z = false;
        jrq jrqVar = this.d;
        goz gozVar = this.c;
        switch (b) {
            case 0:
                jrqVar.getClass();
                if ((jrqVar instanceof irq) && !((irq) jrqVar).a.isEmpty()) {
                    z = true;
                }
                gozVar.a(z);
                break;
            default:
                jrqVar.getClass();
                if ((jrqVar instanceof irq) && !((irq) jrqVar).a.isEmpty()) {
                    z = true;
                }
                gozVar.a(z);
                break;
        }
        return Unit.a;
    }
}
