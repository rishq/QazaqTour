package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u001c\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b \u0010\u0016¨\u0006!À\u0006\u0003"}, d2 = {"Ljti;", "", "Llbt;", "Lnvi;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsyx;", "tag", "a", "(Lsyx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnri;", "liveShareCreateRequest", "c", "(Lnri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "remoteId", "Llvi;", "liveShareSessionData", "Lpbt;", "f", "(JLlvi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldxi;", "liveShareUpdateRequest", DateTokenConverter.CONVERTER_KEY, "(JLdxi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmvi;", "liveShareSessionMessageCreateRequest", "h", "(JLmvi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface jti {
    @c6e("lifeline/sessions")
    Object a(@d6y syx syxVar, Continuation<? super lbt<nvi>> continuation);

    @lro("lifeline/sessions/{sessionId}/safe")
    Object b(@pqp("sessionId") long j, Continuation<? super lbt<nvi>> continuation);

    @lro("lifeline/sessions")
    Object c(@sf3 nri nriVar, Continuation<? super lbt<nvi>> continuation);

    @mro("lifeline/sessions/{sessionId}")
    Object d(@pqp("sessionId") long j, @sf3 dxi dxiVar, Continuation<? super lbt<nvi>> continuation);

    @cx7("lifeline/sessions/{idOrUuid}")
    Object e(@pqp("idOrUuid") long j, Continuation<? super lbt<Unit>> continuation);

    @lro("lifeline/sessions/{sessionId}/data")
    Object f(@pqp("sessionId") long j, @sf3 lvi lviVar, Continuation<? super lbt<pbt>> continuation);

    @c6e("lifeline/sessions")
    Object g(Continuation<? super lbt<nvi>> continuation);

    @lro("lifeline/sessions/{sessionId}/messages")
    Object h(@pqp("sessionId") long j, @sf3 mvi mviVar, Continuation<? super lbt<pbt>> continuation);
}
