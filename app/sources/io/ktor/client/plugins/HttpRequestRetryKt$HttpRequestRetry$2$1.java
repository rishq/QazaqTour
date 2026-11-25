package io.ktor.client.plugins;

import defpackage.lwx;
import defpackage.pf8;
import defpackage.y3e;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/api/Send$Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1", f = "HttpRequestRetry.kt", l = {352, 355, 371}, m = "invokeSuspend")
public final class HttpRequestRetryKt$HttpRequestRetry$2$1 extends lwx implements y3e {
    final /* synthetic */ Function2<Long, Continuation<? super Unit>, Object> $delay;
    final /* synthetic */ Function2<HttpRetryDelayContext, Integer, Long> $delayMillis;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ Function2<HttpRetryModifyRequestContext, HttpRequestBuilder, Unit> $modifyRequest;
    final /* synthetic */ y3e $shouldRetry;
    final /* synthetic */ y3e $shouldRetryOnException;
    final /* synthetic */ ClientPluginBuilder<HttpRequestRetryConfig> $this_createClientPlugin;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequestRetryKt$HttpRequestRetry$2$1(y3e y3eVar, y3e y3eVar2, int i, Function2<? super HttpRetryDelayContext, ? super Integer, Long> function2, Function2<? super HttpRetryModifyRequestContext, ? super HttpRequestBuilder, Unit> function3, ClientPluginBuilder<HttpRequestRetryConfig> clientPluginBuilder, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super HttpRequestRetryKt$HttpRequestRetry$2$1> continuation) {
        super(3, continuation);
        this.$shouldRetry = y3eVar;
        this.$shouldRetryOnException = y3eVar2;
        this.$maxRetries = i;
        this.$delayMillis = function2;
        this.$modifyRequest = function3;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$delay = function4;
    }

    @Override // defpackage.y3e
    public final Object invoke(Send.Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        HttpRequestRetryKt$HttpRequestRetry$2$1 httpRequestRetryKt$HttpRequestRetry$2$1 = new HttpRequestRetryKt$HttpRequestRetry$2$1(this.$shouldRetry, this.$shouldRetryOnException, this.$maxRetries, this.$delayMillis, this.$modifyRequest, this.$this_createClientPlugin, this.$delay, continuation);
        httpRequestRetryKt$HttpRequestRetry$2$1.L$0 = sender;
        httpRequestRetryKt$HttpRequestRetry$2$1.L$1 = httpRequestBuilder;
        return httpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x014e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0150 A[Catch: all -> 0x0131, PHI: r0 r7 r8 r9 r10 r11 r12 r13 r14 r15
  0x0150: PHI (r0v6 java.lang.Object) = (r0v11 java.lang.Object), (r0v23 java.lang.Object) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r7v5 int) = (r7v6 int), (r7v11 int) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r8v6 int) = (r8v8 int), (r8v16 int) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r9v3 io.ktor.client.request.HttpRequestBuilder) = (r9v4 io.ktor.client.request.HttpRequestBuilder), (r9v14 io.ktor.client.request.HttpRequestBuilder) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r10v4 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>) = 
  (r10v5 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>)
  (r10v17 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>)
 binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r11v4 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>) = 
  (r11v5 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>)
  (r11v15 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>)
 binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r12v4 y3e) = (r12v5 y3e), (r12v16 y3e) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r13v4 y3e) = (r13v5 y3e), (r13v12 y3e) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r14v4 io.ktor.client.request.HttpRequestBuilder) = (r14v5 io.ktor.client.request.HttpRequestBuilder), (r14v11 io.ktor.client.request.HttpRequestBuilder) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r15v5 io.ktor.client.plugins.api.Send$Sender) = (r15v6 io.ktor.client.plugins.api.Send$Sender), (r15v11 io.ktor.client.plugins.api.Send$Sender) binds: [B:42:0x014c, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0131, blocks: (B:38:0x011c, B:41:0x0134, B:44:0x0150, B:46:0x0158), top: B:64:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0158 A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #1 {all -> 0x0131, blocks: (B:38:0x011c, B:41:0x0134, B:44:0x0150, B:46:0x0158), top: B:64:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x017c A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:48:0x0171, B:52:0x017c, B:12:0x006d, B:17:0x009b), top: B:63:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01ee -> B:8:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
