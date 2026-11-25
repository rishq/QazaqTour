package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lxca;", "", "", "mapId", "videoId", "Llbt;", "", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AllTrails.infra:infra-network-service-video"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface xca {
    @cx7("maps/{mapId}/videos/{videoId}")
    Object a(@pqp("mapId") long j, @pqp("videoId") long j2, Continuation<? super lbt<Unit>> continuation);
}
