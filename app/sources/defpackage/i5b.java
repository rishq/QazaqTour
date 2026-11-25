package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.mapbox.maps.MapboxMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001:\u0001\u0012J*\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00070\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0003\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, d2 = {"Li5b;", "", "", "experimentId", "Llbt;", "", "Lad20;", "Lcom/qazaqtour/vendor/amplitude/management/api/models/data/VariantListResponse;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", MapboxMap.QFE_LIMIT, "Le5b;", "b", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "experimentKey", "a", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h5b", "vendor-amplitude-management-api"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface i5b {
    public static final h5b a = h5b.a;

    @c6e("experiments")
    Object a(@itr(Action.KEY_ATTRIBUTE) String str, @itr(MapboxMap.QFE_LIMIT) int i, Continuation<? super lbt<e5b>> continuation);

    @c6e("experiments")
    Object b(@itr(MapboxMap.QFE_LIMIT) int i, Continuation<? super lbt<e5b>> continuation);

    @c6e("experiments/{id}/variants")
    Object c(@pqp("id") String str, Continuation<? super lbt<List<ad20>>> continuation);
}
