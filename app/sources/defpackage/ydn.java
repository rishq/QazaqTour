package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0006J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lydn;", "", "", "userId", "Lkcn;", DateTokenConverter.CONVERTER_KEY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfan;", "request", "Llbt;", "", "b", "(JLfan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", RtspHeaders.Values.URL, "jsonPayload", "e", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lodn;", "c", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ydn {
    @c6e
    Object a(@zp10 String str, Continuation<? super lbt<odn>> continuation);

    @lro("community/notifications/v0/inboxes/{userId}/read-notifications")
    Object b(@pqp("userId") long j, @sf3 fan fanVar, Continuation<? super lbt<Unit>> continuation);

    @c6e("community/notifications/v1/inboxes/{userId}")
    Object c(@pqp("userId") long j, Continuation<? super lbt<odn>> continuation);

    @c6e("community/notifications/v0/inboxes/{userId}/metadata")
    Object d(@pqp("userId") long j, Continuation<? super kcn> continuation);

    @lro
    Object e(@zp10 String str, @sf3 String str2, Continuation<? super lbt<Unit>> continuation);
}
