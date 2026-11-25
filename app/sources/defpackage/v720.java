package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J8\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lv720;", "", "", "userRemoteId", "", "startDate", "endDate", "Llbt;", "Ld820;", "a", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbb;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmb20;", "userUuid", DateTokenConverter.CONVERTER_KEY, "(Lmb20;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface v720 {
    static /* synthetic */ Object c(v720 v720Var, long j, String str, lwx lwxVar, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        return v720Var.a(j, str, null, lwxVar);
    }

    @c6e("v2/users/{userRemoteId}/stats")
    Object a(@pqp("userRemoteId") long j, @itr("startDate") String str, @itr("endDate") String str2, Continuation<? super lbt<d820>> continuation);

    @c6e("users/{userRemoteId}/achievements")
    Object b(@pqp("userRemoteId") long j, Continuation<? super lbt<bb>> continuation);

    @c6e("v4/users/{userUuid}/achievements")
    Object d(@pqp("userUuid") mb20 mb20Var, Continuation<? super lbt<bb>> continuation);
}
