package io.ktor.client.plugins.sse;

import defpackage.add;
import defpackage.lwx;
import defpackage.pf8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ladd;", "Lio/ktor/sse/ServerSentEvent;", "", "<anonymous>", "(Ladd;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1", f = "DefaultClientSSESession.kt", l = {48, 53, 57}, m = "invokeSuspend")
public final class DefaultClientSSESession$_incoming$1 extends lwx implements Function2<add, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$1(DefaultClientSSESession defaultClientSSESession, Continuation<? super DefaultClientSSESession$_incoming$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultClientSSESession;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultClientSSESession$_incoming$1 defaultClientSSESession$_incoming$1 = new DefaultClientSSESession$_incoming$1(this.this$0, continuation);
        defaultClientSSESession$_incoming$1.L$0 = obj;
        return defaultClientSSESession$_incoming$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(add addVar, Continuation<? super Unit> continuation) {
        return ((DefaultClientSSESession$_incoming$1) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[PHI: r8
  0x0096: PHI (r8v3 add) = (r8v8 add), (r8v9 add) binds: [B:23:0x0066, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:15:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a8 -> B:13:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ab -> B:13:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L18
            java.lang.Object r1 = r7.L$0
            add r1 = (defpackage.add) r1
            defpackage.hzg.W(r8)
            r8 = r1
            goto L36
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L1f:
            java.lang.Object r1 = r7.L$0
            add r1 = (defpackage.add) r1
            defpackage.hzg.W(r8)
            goto L89
        L27:
            java.lang.Object r1 = r7.L$0
            add r1 = (defpackage.add) r1
            defpackage.hzg.W(r8)
            goto L62
        L2f:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.L$0
            add r8 = (defpackage.add) r8
        L36:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            kotlin.coroutines.CoroutineContext r1 = r1.getCoroutineContext()
            boolean r1 = defpackage.cn3.c0(r1)
            if (r1 == 0) goto Laf
        L42:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            kotlin.coroutines.CoroutineContext r1 = r1.getCoroutineContext()
            boolean r1 = defpackage.cn3.c0(r1)
            if (r1 == 0) goto L96
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            io.ktor.utils.io.ByteReadChannel r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getInput$p(r1)
            r7.L$0 = r8
            r7.label = r4
            java.lang.Object r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$tryParseEvent(r1, r5, r7)
            if (r1 != r0) goto L5f
            goto Laa
        L5f:
            r6 = r1
            r1 = r8
            r8 = r6
        L62:
            io.ktor.sse.ServerSentEvent r8 = (io.ktor.sse.ServerSentEvent) r8
            if (r8 != 0) goto L68
            r8 = r1
            goto L96
        L68:
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$isCommentsEvent(r5, r8)
            if (r5 == 0) goto L78
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getShowCommentEvents$p(r5)
            if (r5 == 0) goto L89
        L78:
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$isRetryEvent(r5, r8)
            if (r5 == 0) goto L8b
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getShowRetryEvents$p(r5)
            if (r5 == 0) goto L89
            goto L8b
        L89:
            r8 = r1
            goto L42
        L8b:
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L89
            goto Laa
        L96:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            boolean r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getNeedToReconnect$p(r1)
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            if (r1 == 0) goto Lab
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$doReconnection(r5, r7)
            if (r1 != r0) goto L36
        Laa:
            return r0
        Lab:
            io.ktor.client.plugins.sse.DefaultClientSSESession.access$close(r5)
            goto L36
        Laf:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
