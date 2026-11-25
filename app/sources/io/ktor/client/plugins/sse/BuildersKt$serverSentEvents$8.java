package io.ktor.client.plugins.sse;

import ch.qos.logback.classic.Level;
import defpackage.pf8;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.sse.BuildersKt", f = "builders.kt", l = {648, 650}, m = "serverSentEvents-Mswn-_c")
public final class BuildersKt$serverSentEvents$8 extends yk6 {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public BuildersKt$serverSentEvents$8(Continuation<? super BuildersKt$serverSentEvents$8> continuation) {
        super(continuation);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Level.ALL_INT;
        return BuildersKt.m434serverSentEventsMswn_c(null, null, null, null, null, null, null, this);
    }
}
