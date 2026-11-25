package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\b\t\u0010\nJ,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\b\f\u0010\rJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Ldna;", "", "", "mapRemoteId", "routeRemoteId", "Lcf10;", "request", "Llbt;", "Lpbt;", "c", "(JJLcf10;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldt;", "j", "(JLcf10;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "QazaqTour:custom-route-editor-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface dna {
    @cx7("maps/{mapRemoteId}/routes/{routeRemoteId}")
    Object a(@pqp("mapRemoteId") long j, @pqp("routeRemoteId") long j2, Continuation<? super lbt<pbt>> continuation);

    @mro("maps/{mapRemoteId}/routes/{routeRemoteId}")
    Object c(@pqp("mapRemoteId") long j, @pqp("routeRemoteId") long j2, @sf3 cf10 cf10Var, Continuation<? super lbt<pbt>> continuation);

    @lro("maps/{mapRemoteId}/routes")
    Object j(@pqp("mapRemoteId") long j, @sf3 cf10 cf10Var, Continuation<? super lbt<dt>> continuation);
}
