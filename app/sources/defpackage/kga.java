package defpackage;

import com.mapbox.common.HttpHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lkga;", "", "", "trailId", "", HttpHeaders.DATE, "sentenceUnits", "Llbt;", "Lbn00;", "b", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "QazaqTour:trails-advanced-conditions-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface kga {
    @c6e("weather-service/v2/trails/{trailId}/conditions")
    Object b(@pqp("trailId") long j, @itr(HttpHeaders.DATE) String str, @itr("sentenceUnits") String str2, Continuation<? super lbt<bn00>> continuation);
}
