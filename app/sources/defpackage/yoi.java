package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yoi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qew c;

    public /* synthetic */ yoi(qew qewVar, byte b) {
        this.b = b;
        this.c = qewVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        qew qewVar = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                th.getClass();
                qewVar.c(th);
                break;
            default:
                th.getClass();
                y.b("SharingWorker", "Error retrieving sharable link", th);
                qewVar.a(th);
                break;
        }
        return Unit.a;
    }
}
