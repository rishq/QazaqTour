package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H§@¢\u0006\u0004\b\u000b\u0010\tJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lrca;", "", "Lstv;", "setCodeRequest", "Llbt;", "", "a", "(Lstv;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf520;", "e", "Lpg10;", "uploadCourseRequest", "Lsg10;", DateTokenConverter.CONVERTER_KEY, "(Lpg10;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwf10;", "updateUserRequest", "c", "(Lwf10;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared-coros-integration-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface rca {
    @lro("coros/auth")
    Object a(@sf3 stv stvVar, Continuation<? super lbt<Unit>> continuation);

    @lro("coros/auth/unlink")
    Object b(Continuation<? super lbt<Unit>> continuation);

    @mro("coros/users")
    Object c(@sf3 wf10 wf10Var, Continuation<? super lbt<f520>> continuation);

    @lro("coros/courses")
    Object d(@sf3 pg10 pg10Var, Continuation<? super lbt<sg10>> continuation);

    @c6e("coros/users")
    Object e(Continuation<? super lbt<f520>> continuation);
}
