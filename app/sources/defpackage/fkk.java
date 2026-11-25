package defpackage;

import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lfkk;", "", "Lnu6;", "createMapRequest", "Lcom/qazaqtour/model/rpc/response/MapCollectionResponse;", "b", "(Lnu6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsyx;", "tag", "a", "(Lnu6;Lsyx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "review-flow-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface fkk {
    @lro("v2/maps")
    Object a(@sf3 nu6 nu6Var, @d6y syx syxVar, Continuation<? super MapCollectionResponse> continuation);

    @lro("v2/maps")
    Object b(@sf3 nu6 nu6Var, Continuation<? super MapCollectionResponse> continuation);
}
