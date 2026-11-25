package io.ktor.server.application.debug;

import defpackage.uf;
import defpackage.vo6;
import io.ktor.util.debug.ContextUtilsKt;
import io.ktor.util.debug.plugins.PluginTraceElement;
import io.ktor.util.debug.plugins.PluginsTrace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0080@¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"", "pluginName", "handler", "", "ijDebugReportHandlerStarted", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ijDebugReportHandlerFinished", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {
    public static final Object ijDebugReportHandlerFinished(String str, String str2, Continuation<? super Unit> continuation) {
        Object objUseContextElementInDebugMode = ContextUtilsKt.useContextElementInDebugMode(PluginsTrace.INSTANCE, new uf(str, str2, (byte) 11), continuation);
        return objUseContextElementInDebugMode == vo6.COROUTINE_SUSPENDED ? objUseContextElementInDebugMode : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ijDebugReportHandlerFinished$lambda$1(String str, String str2, PluginsTrace pluginsTrace) {
        pluginsTrace.getClass();
        pluginsTrace.getEventOrder().add(new PluginTraceElement(str, str2, PluginTraceElement.PluginEvent.FINISHED));
        return Unit.a;
    }

    public static final Object ijDebugReportHandlerStarted(String str, String str2, Continuation<? super Unit> continuation) {
        Object objUseContextElementInDebugMode = ContextUtilsKt.useContextElementInDebugMode(PluginsTrace.INSTANCE, new uf(str, str2, (byte) 10), continuation);
        return objUseContextElementInDebugMode == vo6.COROUTINE_SUSPENDED ? objUseContextElementInDebugMode : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ijDebugReportHandlerStarted$lambda$0(String str, String str2, PluginsTrace pluginsTrace) {
        pluginsTrace.getClass();
        pluginsTrace.getEventOrder().add(new PluginTraceElement(str, str2, PluginTraceElement.PluginEvent.STARTED));
        return Unit.a;
    }
}
