package io.ktor.client.engine;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.pf8;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.engine.HttpClientEngine$DefaultImpls", f = "HttpClientEngine.kt", l = {175, SyslogConstants.LOG_LOCAL7}, m = "executeWithinCallContext")
public final class HttpClientEngine$executeWithinCallContext$1 extends yk6 {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public HttpClientEngine$executeWithinCallContext$1(Continuation<? super HttpClientEngine$executeWithinCallContext$1> continuation) {
        super(continuation);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Level.ALL_INT;
        return HttpClientEngine.DefaultImpls.executeWithinCallContext(null, null, this);
    }
}
