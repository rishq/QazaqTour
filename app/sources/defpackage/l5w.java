package defpackage;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l5w implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qew e;

    public /* synthetic */ l5w(long j, long j2, qew qewVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = j2;
        this.e = qewVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        qew qewVar = this.e;
        long j = this.d;
        long j2 = this.c;
        w3w w3wVar = (w3w) obj;
        switch (b) {
            case 0:
                y.e("SharingWorker", String.format("Retrieving shareable links for trail %d photo %d - %s", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j), w3wVar.getPageUrl()}, 3)));
                qewVar.b(w3wVar);
                break;
            default:
                y.e("SharingWorker", String.format("Retrieving shareable links for map %d photo %d - %s", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j), w3wVar.getPageUrl()}, 3)));
                qewVar.b(w3wVar);
                break;
        }
        return Unit.a;
    }
}
