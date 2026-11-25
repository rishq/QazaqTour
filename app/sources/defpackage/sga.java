package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JV\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lsga;", "", "", "latitudeTopLeft", "longitudeTopLeft", "latitudeBottomRight", "longitudeBottomRight", "", MapboxMap.QFE_LIMIT, "", "after", "Llbt;", "Ln7f;", "a", "(DDDDLjava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lvr6;", "request", "Lbw6;", "c", "(Lvr6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "remoteId", "", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "report-conditions-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface sga {
    @c6e("geo-service/ground-reports")
    Object a(@itr("latitudeTopLeft") double d, @itr("longitudeTopLeft") double d2, @itr("latitudeBottomRight") double d3, @itr("longitudeBottomRight") double d4, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("after") String str, Continuation<? super lbt<n7f>> continuation);

    @cx7("ground-reports/{id}")
    Object b(@pqp("id") long j, Continuation<? super lbt<Unit>> continuation);

    @lro("ground-reports")
    Object c(@sf3 vr6 vr6Var, Continuation<? super lbt<bw6>> continuation);
}
