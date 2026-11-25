package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007JB\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0004\b\u000e\u0010\u000fJZ\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0004\b\u0015\u0010\u0016JZ\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00022\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0004\b\u0018\u0010\u0013JB\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00022\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0004\b\u0019\u0010\u000f¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lg9e;", "", "", "trailID", "Llbt;", "Locq;", "f", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "after", "", MapboxMap.QFE_LIMIT, "section", "Laaq;", "b", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "first", "before", "e", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh6q;", "c", "(JLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "areaId", DateTokenConverter.CONVERTER_KEY, "a", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface g9e {
    @c6e("parks/{areaId}/photos/highlights")
    Object a(@pqp("areaId") long j, @itr("after") String str, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("section") String str2, Continuation<? super lbt<aaq>> continuation);

    @c6e("trails/{trailId}/photos/highlights")
    Object b(@pqp("trailId") long j, @itr("after") String str, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("section") String str2, Continuation<? super lbt<aaq>> continuation);

    @c6e("trails/{trailId}/photos/carousel")
    Object c(@pqp("trailId") long j, @itr(MapboxMap.QFE_LIMIT) Integer num, Continuation<? super lbt<h6q>> continuation);

    @c6e("parks/{areaId}/photos/section")
    Object d(@pqp("areaId") long j, @itr("first") String str, @itr("after") String str2, @itr("before") String str3, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("section") String str4, Continuation<? super lbt<aaq>> continuation);

    @c6e("trails/{trailId}/photos/section")
    Object e(@pqp("trailId") long j, @itr("first") String str, @itr("after") String str2, @itr("before") String str3, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("section") String str4, Continuation<? super lbt<aaq>> continuation);

    @c6e("trails/{trailId}/photos/tour")
    Object f(@pqp("trailId") long j, Continuation<? super lbt<ocq>> continuation);
}
