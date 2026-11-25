package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jfk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sfk c;
    public final /* synthetic */ ihn d;

    public /* synthetic */ jfk(sfk sfkVar, ihn ihnVar, byte b) {
        this.b = b;
        this.c = sfkVar;
        this.d = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.d;
        sfk sfkVar = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                tfj.k(sfkVar.F, "MapWorker", "Error updating map", th, null, null, 24);
                ihnVar.a();
                break;
            default:
                tfj.k(sfkVar.F, "MapWorker", "Unable to retrieve maps for user", th, null, null, 24);
                ihnVar.a();
                break;
        }
        return Unit.a;
    }
}
