package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fym implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hym c;

    public /* synthetic */ fym(hym hymVar, byte b) {
        this.b = b;
        this.c = hymVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hym hymVar = this.c;
        switch (b) {
            case 0:
                hymVar.h.c("network_request", vq1.DROP);
                break;
            default:
                hymVar.h.c("network_request", vq1.DROP);
                break;
        }
        return Unit.a;
    }
}
