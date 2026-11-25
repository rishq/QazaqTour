package defpackage;

import com.qazaqtour.model.rpc.response.TileCacheAreaCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cgk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ egk c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ee5 e;

    public /* synthetic */ cgk(egk egkVar, long j, ee5 ee5Var, byte b) {
        this.b = b;
        this.c = egkVar;
        this.d = j;
        this.e = ee5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ee5 ee5Var = this.e;
        long j = this.d;
        egk egkVar = this.c;
        TileCacheAreaCollectionResponse tileCacheAreaCollectionResponse = (TileCacheAreaCollectionResponse) obj;
        switch (b) {
            case 0:
                List<jsy> tileCacheAreas = tileCacheAreaCollectionResponse.getTileCacheAreas();
                tileCacheAreas.getClass();
                if (!tileCacheAreas.isEmpty()) {
                    jsy jsyVar = tileCacheAreaCollectionResponse.getTileCacheAreas().get(0);
                    jsyVar.getClass();
                    ((v78) egkVar.a).J(jsyVar, j);
                    tfj.i(egkVar.c, "MapWorkerTileCacheAreaDelegate", d6e.i(j, "TCA upload finished for "), null, 12);
                }
                ee5Var.a();
                break;
            default:
                List<jsy> tileCacheAreas2 = tileCacheAreaCollectionResponse.getTileCacheAreas();
                tileCacheAreas2.getClass();
                if (!tileCacheAreas2.isEmpty()) {
                    jsy jsyVar2 = tileCacheAreaCollectionResponse.getTileCacheAreas().get(0);
                    jsyVar2.getClass();
                    ((v78) egkVar.a).J(jsyVar2, j);
                    tfj.i(egkVar.c, "MapWorkerTileCacheAreaDelegate", d6e.i(j, "TCA update finished for "), null, 12);
                }
                ee5Var.a();
                break;
        }
        return Unit.a;
    }
}
