package io.ktor.client.plugins.api;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.c4e;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.y3e;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002=\u00129\u00127\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0002\b\t0\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJT\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2;\u0010\u000e\u001a7\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0002\b\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/client/plugins/api/TransformResponseBodyHook;", "Lio/ktor/client/plugins/api/ClientHook;", "Lkotlin/Function5;", "Lio/ktor/client/plugins/api/TransformResponseBodyContext;", "Lio/ktor/client/statement/HttpResponse;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/util/reflect/TypeInfo;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "<init>", "()V", "Lio/ktor/client/HttpClient;", "client", "handler", "", "install", "(Lio/ktor/client/HttpClient;Lc4e;)V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransformResponseBodyHook implements ClientHook<c4e> {
    public static final TransformResponseBodyHook INSTANCE = new TransformResponseBodyHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.TransformResponseBodyHook$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", l = {113, SyslogConstants.LOG_CLOCK}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        final /* synthetic */ c4e $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c4e c4eVar, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$handler = c4eVar;
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
        
            if (r4.proceedWith(r11, r10) == r0) goto L30;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L18
                if (r1 != r3) goto L12
                defpackage.hzg.W(r12)
                goto L91
            L12:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r11)
                return r2
            L18:
                java.lang.Object r1 = r11.L$1
                io.ktor.util.reflect.TypeInfo r1 = (io.ktor.util.reflect.TypeInfo) r1
                java.lang.Object r4 = r11.L$0
                io.ktor.util.pipeline.PipelineContext r4 = (io.ktor.util.pipeline.PipelineContext) r4
                defpackage.hzg.W(r12)
                r10 = r11
                goto L63
            L25:
                defpackage.hzg.W(r12)
                java.lang.Object r12 = r11.L$0
                io.ktor.util.pipeline.PipelineContext r12 = (io.ktor.util.pipeline.PipelineContext) r12
                java.lang.Object r1 = r12.getSubject()
                io.ktor.client.statement.HttpResponseContainer r1 = (io.ktor.client.statement.HttpResponseContainer) r1
                io.ktor.util.reflect.TypeInfo r9 = r1.getExpectedType()
                java.lang.Object r8 = r1.getResponse()
                boolean r1 = r8 instanceof io.ktor.utils.io.ByteReadChannel
                if (r1 != 0) goto L41
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            L41:
                c4e r5 = r11.$handler
                io.ktor.client.plugins.api.TransformResponseBodyContext r6 = new io.ktor.client.plugins.api.TransformResponseBodyContext
                r6.<init>()
                java.lang.Object r1 = r12.getContext()
                io.ktor.client.call.HttpClientCall r1 = (io.ktor.client.call.HttpClientCall) r1
                io.ktor.client.statement.HttpResponse r7 = r1.getResponse()
                r11.L$0 = r12
                r11.L$1 = r9
                r11.label = r4
                r10 = r11
                java.lang.Object r11 = r5.invoke(r6, r7, r8, r9, r10)
                if (r11 != r0) goto L60
                goto L90
            L60:
                r4 = r12
                r1 = r9
                r12 = r11
            L63:
                if (r12 != 0) goto L68
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            L68:
                boolean r11 = r12 instanceof io.ktor.http.content.NullBody
                if (r11 != 0) goto L7f
                ceh r11 = r1.getType()
                boolean r11 = r11.q(r12)
                if (r11 == 0) goto L77
                goto L7f
            L77:
                java.lang.String r11 = "transformResponseBody returned "
                java.lang.String r0 = " but expected value of type "
                defpackage.wg3.o(r11, r12, r0, r1)
                return r2
            L7f:
                io.ktor.client.statement.HttpResponseContainer r11 = new io.ktor.client.statement.HttpResponseContainer
                r11.<init>(r1, r12)
                r10.L$0 = r2
                r10.L$1 = r2
                r10.label = r3
                java.lang.Object r11 = r4.proceedWith(r11, r10)
                if (r11 != r0) goto L91
            L90:
                return r0
            L91:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformResponseBodyHook.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private TransformResponseBodyHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient client, c4e handler) {
        client.getClass();
        handler.getClass();
        client.getResponsePipeline().intercept(HttpResponsePipeline.INSTANCE.getTransform(), new AnonymousClass1(handler, null));
    }
}
