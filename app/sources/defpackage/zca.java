package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\b\b\u0001\u0010\r\u001a\u00020\f2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0017\u0010\u000bJ \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0018\u0010\u000bJ \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u001a\u0010\u000b¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lzca;", "", "Lkhu;", "request", "Llbt;", "Lpya;", "b", "(Lkhu;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "eventId", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userRemoteId", "after", "", MapboxMap.QFE_LIMIT, "Lqx10;", DateTokenConverter.CONVERTER_KEY, "(JLjava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Lkhu;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxwa;", "a", "e", "", "g", "QazaqTour.feature:feature-hike-together-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface zca {
    @lro("events/{eventId}/attendees")
    Object a(@pqp("eventId") String str, Continuation<? super lbt<xwa>> continuation);

    @lro("events")
    Object b(@sf3 khu khuVar, Continuation<? super lbt<pya>> continuation);

    @c6e("events/{eventId}")
    Object c(@pqp("eventId") String str, Continuation<? super lbt<pya>> continuation);

    @c6e("users/{userRemoteId}/events")
    Object d(@pqp("userRemoteId") long j, @itr("after") String str, @itr(MapboxMap.QFE_LIMIT) Integer num, Continuation<? super lbt<qx10>> continuation);

    @cx7("events/{eventId}/attendees")
    Object e(@pqp("eventId") String str, Continuation<? super lbt<xwa>> continuation);

    @mro("events/{eventId}")
    Object f(@pqp("eventId") String str, @sf3 khu khuVar, Continuation<? super lbt<pya>> continuation);

    @cx7("events/{eventId}")
    Object g(@pqp("eventId") String str, Continuation<? super lbt<Unit>> continuation);
}
