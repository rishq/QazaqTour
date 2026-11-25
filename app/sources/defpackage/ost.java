package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.mapbox.maps.MapboxMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0088\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u0011\u0010\u0012J\u008a\u0001\u0010\u0015\u001a\u00020\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010!\u001a\u00020\u001b2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010 \u001a\u00020\u001bH§@¢\u0006\u0004\b!\u0010\"J$\u0010'\u001a\u00020&2\b\b\u0001\u0010#\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b'\u0010(J\u001a\u0010)\u001a\u00020&2\b\b\u0001\u0010#\u001a\u00020\u0002H§@¢\u0006\u0004\b)\u0010\u001a¨\u0006*À\u0006\u0003"}, d2 = {"Lost;", "", "", "idOrSlug", "", "page", "perPage", "", "sortKey", "", "includeActivityFacets", "", "activities", "months", "ratings", "query", "Ldst;", "b", "(JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", MapboxMap.QFE_LIMIT, "e", "(JLjava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trailRemoteId", "Lwpt;", "f", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loht;", IntegerTokenConverter.CONVERTER_KEY, "Lmht;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "review", DateTokenConverter.CONVERTER_KEY, "(JLoht;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reviewRemoteId", "Lqrt;", "request", "Lbmt$e;", "a", "(JLqrt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ost {
    static /* synthetic */ Object c(ost ostVar, long j, String str, boolean z, List list, List list2, List list3, String str2, String str3, yk6 yk6Var, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        return ostVar.e(j, str, z, list, list2, list3, str2, str3, null, yk6Var);
    }

    @lro("reviews/{reviewRemoteId}/vote")
    Object a(@pqp("reviewRemoteId") long j, @sf3 qrt qrtVar, Continuation<? super bmt.e> continuation);

    @lro("v1/trails/{idOrSlug}/reviews/search")
    Object b(@pqp("idOrSlug") long j, @itr("page") Integer num, @itr("perPage") Integer num2, @itr("sortOption") String str, @itr("includeActivityFacets") boolean z, @itr("activity[]") List<String> list, @itr("month[]") List<String> list2, @itr("rating[]") List<Integer> list3, @itr("query") String str2, Continuation<? super dst> continuation);

    @lro("trails/{trailRemoteId}/difficulty_review")
    Object d(@pqp("trailRemoteId") long j, @sf3 oht ohtVar, Continuation<? super oht> continuation);

    @lro("v2/trails/{idOrSlug}/reviews/search")
    Object e(@pqp("idOrSlug") long j, @itr("sortOption") String str, @itr("includeActivityFacets") boolean z, @itr("activity[]") List<String> list, @itr("month[]") List<String> list2, @itr("rating[]") List<Integer> list3, @itr("query") String str2, @itr("after") String str3, @itr(MapboxMap.QFE_LIMIT) Integer num, Continuation<? super dst> continuation);

    @c6e("v2/trails/{trailRemoteId}/review_summary")
    Object f(@pqp("trailRemoteId") long j, Continuation<? super wpt> continuation);

    @cx7("reviews/{reviewRemoteId}/vote")
    Object g(@pqp("reviewRemoteId") long j, Continuation<? super bmt.e> continuation);

    @c6e("trails/difficulty_review/chips")
    Object h(Continuation<? super mht> continuation);

    @c6e("trails/{trailRemoteId}/difficulty_review")
    Object i(@pqp("trailRemoteId") long j, Continuation<? super oht> continuation);
}
