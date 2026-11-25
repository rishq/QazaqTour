package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bgk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ egk c;
    public final /* synthetic */ ee5 d;

    public /* synthetic */ bgk(egk egkVar, ee5 ee5Var, byte b) {
        this.b = b;
        this.c = egkVar;
        this.d = ee5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ee5 ee5Var = this.d;
        egk egkVar = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                th.getClass();
                tfj.k(egkVar.c, "MapWorkerTileCacheAreaDelegate", "createTileCacheArea failed", th, null, null, 24);
                ee5Var.onError(th);
                break;
            default:
                th.getClass();
                tfj.k(egkVar.c, "MapWorkerTileCacheAreaDelegate", "updateTileCacheArea failed", th, null, null, 24);
                ee5Var.onError(th);
                break;
        }
        return Unit.a;
    }
}
