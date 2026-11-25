package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000eH§@¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0012\u0010\r¨\u0006\u0013À\u0006\u0003"}, d2 = {"Ljha;", "", "Lnxw;", "request", "Llbt;", "Lx2n;", "a", "(Lnxw;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "taskId", "La3n;", "Lwxw;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le6u;", "b", "(Le6u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq6u;", "c", "AllTrails:custom-route-editor-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface jha {
    @lro("xxxxxxxxxxxxxxxagents/nigel/route-planner/split-route")
    Object a(@sf3 nxw nxwVar, Continuation<? super lbt<x2n>> continuation);

    @lro("xxxxxxxxxxxxxxxagents/nigel/route-planner/route-summary")
    Object b(@sf3 e6u e6uVar, Continuation<? super lbt<x2n>> continuation);

    @c6e("xxxxxxxxxxxxxxxagents/nigel/route-planner/route-summary/{taskId}")
    @wkf({"Cache-Control: no-cache"})
    Object c(@pqp("taskId") String str, Continuation<? super lbt<a3n<q6u>>> continuation);

    @c6e("xxxxxxxxxxxxxxxagents/nigel/route-planner/split-route/{taskId}")
    @wkf({"Cache-Control: no-cache"})
    Object d(@pqp("taskId") String str, Continuation<? super lbt<a3n<wxw>>> continuation);
}
