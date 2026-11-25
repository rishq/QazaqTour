package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\b\u000b\fJ:\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lsia;", "", "", MapboxMap.QFE_LIMIT, "", "latitude", "longitude", "Llbt;", "Loia;", "a", "(Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ria", "lia", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface sia {
    @c6e("explore/v1/query_suggestions")
    Object a(@itr(MapboxMap.QFE_LIMIT) Integer num, @itr("location[center][lat]") Double d, @itr("location[center][lng]") Double d2, Continuation<? super lbt<oia>> continuation);
}
