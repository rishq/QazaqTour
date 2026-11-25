package io.ktor.client.plugins;

import defpackage.y3e;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B5\u0012,\u0010\t\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002j\u0002`\b¢\u0006\u0004\b\n\u0010\u000bR=\u0010\t\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/client/plugins/RequestExceptionHandlerWrapper;", "Lio/ktor/client/plugins/HandlerWrapper;", "Lkotlin/Function3;", "", "Lio/ktor/client/request/HttpRequest;", "Lkotlin/coroutines/Continuation;", "", "", "Lio/ktor/client/plugins/CallRequestExceptionHandler;", "handler", "<init>", "(Ly3e;)V", "Ly3e;", "getHandler", "()Ly3e;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestExceptionHandlerWrapper implements HandlerWrapper {
    private final y3e handler;

    public RequestExceptionHandlerWrapper(y3e y3eVar) {
        y3eVar.getClass();
        this.handler = y3eVar;
    }

    public final y3e getHandler() {
        return this.handler;
    }
}
