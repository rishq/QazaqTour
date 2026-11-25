package io.ktor.client.plugins.sse;

import defpackage.to6;
import defpackage.ycd;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/ktor/client/plugins/sse/SSESession;", "Lto6;", "Lycd;", "Lio/ktor/sse/ServerSentEvent;", "getIncoming", "()Lycd;", "incoming", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SSESession extends to6 {
    @Override // defpackage.to6
    /* synthetic */ CoroutineContext getCoroutineContext();

    ycd getIncoming();
}
