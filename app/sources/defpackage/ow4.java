package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\f\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u0007J*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0007¨\u0006\u0014À\u0006\u0003"}, d2 = {"Low4;", "", "", "listId", "Llbt;", "Lbx4;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljt4;", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listSlug", DateTokenConverter.CONVERTER_KEY, "userId", "", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RtspHeaders.Values.URL, "b", "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ow4 {
    @mro("lists/{listId}/owner/{userId}")
    Object a(@pqp("listId") String str, @pqp("userId") String str2, Continuation<? super lbt<Unit>> continuation);

    @cx7
    Object b(@zp10 String str, Continuation<? super lbt<bx4>> continuation);

    @c6e("lists/{listId}/collaborators")
    Object c(@pqp("listId") String str, Continuation<? super lbt<bx4>> continuation);

    @c6e("lists/{listSlug}/alert?slug=true")
    Object d(@pqp("listSlug") String str, Continuation<? super lbt<jt4>> continuation);

    @c6e("lists/{listId}/alert")
    Object e(@pqp("listId") long j, Continuation<? super lbt<jt4>> continuation);
}
