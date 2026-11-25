package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0004\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Laca;", "", "", "mapId", "Lpba;", "request", "Llbt;", "Lzba;", "c", "(JLpba;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AllTrails.infra:infra-network-service-video"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface aca {
    @lro("maps/{mapId}/videos")
    Object c(@pqp("mapId") long j, @sf3 pba pbaVar, Continuation<? super lbt<zba>> continuation);
}
