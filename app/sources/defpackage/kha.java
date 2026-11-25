package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.maps.MapboxMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00122\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H§@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lkha;", "", "", MapboxMap.QFE_LIMIT, "", "nextPage", "Llbt;", "Lawn;", "f", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lt6t;", "parameters", "Lyfl;", "imagePart", "Lmln;", "e", "(Ljava/util/Map;Lyfl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "", "b", "(JLyfl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgkn;", "body", DateTokenConverter.CONVERTER_KEY, "(JLgkn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llun;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface kha {
    @c6e("observations/stats")
    Object a(Continuation<? super lbt<lun>> continuation);

    @xfl
    @lro("observations/{observationId}/photos")
    Object b(@pqp("observationId") long j, @ipp yfl yflVar, Continuation<lbt<Unit>> continuation);

    @cx7("observations/{observationId}")
    Object c(@pqp("observationId") long j, Continuation<? super lbt<Unit>> continuation);

    @lro("observations/{observationId}/reports")
    Object d(@pqp("observationId") long j, @sf3 gkn gknVar, Continuation<? super lbt<Unit>> continuation);

    @xfl
    @lro("observations")
    Object e(@kpp Map<String, t6t> map, @ipp yfl yflVar, Continuation<lbt<mln>> continuation);

    @c6e("observations")
    Object f(@itr(MapboxMap.QFE_LIMIT) int i, @itr("after") String str, Continuation<? super lbt<awn>> continuation);
}
