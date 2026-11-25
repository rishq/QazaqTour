package io.ktor.client.plugins;

import com.mapbox.common.logger.LogPriority;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.y3e;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", f = "HttpSend.kt", l = {98, LogPriority.NONE}, m = "invokeSuspend")
public final class HttpSend$Plugin$install$1 extends lwx implements y3e {
    final /* synthetic */ HttpSend $plugin;
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpSend$Plugin$install$1(HttpSend httpSend, HttpClient httpClient, Continuation<? super HttpSend$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$plugin = httpSend;
        this.$scope = httpClient;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.$plugin, this.$scope, continuation);
        httpSend$Plugin$install$1.L$0 = pipelineContext;
        httpSend$Plugin$install$1.L$1 = obj;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r1.proceedWith((io.ktor.client.call.HttpClientCall) r9, r8) == r0) goto L21;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L12
            defpackage.hzg.W(r9)
            goto L88
        L12:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r4
        L18:
            java.lang.Object r1 = r8.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            defpackage.hzg.W(r9)
            goto L7b
        L20:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            java.lang.Object r9 = r8.L$1
            boolean r5 = r9 instanceof io.ktor.http.content.OutgoingContent
            if (r5 == 0) goto L8b
            java.lang.Object r5 = r1.getContext()
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r5.setBody(r9)
            r5.setBodyType(r4)
            io.ktor.client.plugins.HttpSend$DefaultSender r9 = new io.ktor.client.plugins.HttpSend$DefaultSender
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            int r5 = io.ktor.client.plugins.HttpSend.access$getMaxSendCount$p(r5)
            io.ktor.client.HttpClient r6 = r8.$scope
            r9.<init>(r5, r6)
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            java.util.List r5 = io.ktor.client.plugins.HttpSend.access$getInterceptors$p(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.v0(r5)
            java.util.Iterator r5 = r5.iterator()
        L57:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L6a
            java.lang.Object r6 = r5.next()
            y3e r6 = (defpackage.y3e) r6
            io.ktor.client.plugins.HttpSend$InterceptedSender r7 = new io.ktor.client.plugins.HttpSend$InterceptedSender
            r7.<init>(r6, r9)
            r9 = r7
            goto L57
        L6a:
            java.lang.Object r5 = r1.getContext()
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = r9.execute(r5, r8)
            if (r9 != r0) goto L7b
            goto L87
        L7b:
            io.ktor.client.call.HttpClientCall r9 = (io.ktor.client.call.HttpClientCall) r9
            r8.L$0 = r4
            r8.label = r2
            java.lang.Object r8 = r1.proceedWith(r9, r8)
            if (r8 != r0) goto L88
        L87:
            return r0
        L88:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L8b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "\n|Fail to prepare request body for sending. \n|The body type is: "
            r8.<init>(r0)
            java.lang.Class r9 = r9.getClass()
            uos r0 = defpackage.tos.a
            ceh r9 = r0.b(r9)
            r8.append(r9)
            java.lang.String r9 = ", with Content-Type: "
            r8.append(r9)
            java.lang.Object r9 = r1.getContext()
            io.ktor.http.HttpMessageBuilder r9 = (io.ktor.http.HttpMessageBuilder) r9
            io.ktor.http.ContentType r9 = io.ktor.http.HttpMessagePropertiesKt.contentType(r9)
            r8.append(r9)
            java.lang.String r9 = ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = defpackage.ndx.d(r8)
            defpackage.k530.d(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpSend$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
