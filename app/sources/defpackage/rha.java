package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lrha;", "", "", "trailId", "Llbt;", "Lb2q;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltzp;", "request", "", "a", "(Ltzp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notificationId", "c", "permits-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface rha {
    @lro("geo-service/permits/notifications")
    Object a(@sf3 tzp tzpVar, Continuation<? super lbt<Unit>> continuation);

    @c6e("geo-service/permits/trails/{trailId}")
    Object b(@pqp("trailId") long j, Continuation<? super lbt<b2q>> continuation);

    @cx7("geo-service/permits/notifications/{notificationId}")
    Object c(@pqp("notificationId") long j, Continuation<? super lbt<Unit>> continuation);
}
