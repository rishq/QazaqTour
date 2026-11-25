package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\b\u000bJ2\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lmca;", "", "Lmb20;", "userUuid", "", MapboxMap.QFE_LIMIT, "", "nextPageCursor", "Llca;", "a", "(Lmb20;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ica", "AllTrails:user-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface mca {
    @c6e("v4/users/{userUuid}/trails/completed")
    Object a(@pqp("userUuid") mb20 mb20Var, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("after") String str, Continuation<? super lca> continuation);
}
