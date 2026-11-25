package io.ktor.client.plugins.observer;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.y3e;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/observer/AfterReceiveHook$Context;", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1", f = "ResponseObserver.kt", l = {71, SyslogConstants.LOG_AUTHPRIV}, m = "invokeSuspend")
public final class ResponseObserverKt$ResponseObserver$2$1 extends lwx implements y3e {
    final /* synthetic */ Function1<HttpClientCall, Boolean> $filter;
    final /* synthetic */ Function2<HttpResponse, Continuation<? super Unit>, Object> $responseHandler;
    final /* synthetic */ ClientPluginBuilder<ResponseObserverConfig> $this_createClientPlugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1", f = "ResponseObserver.kt", l = {SyslogConstants.LOG_CRON, 76}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<HttpResponse, Continuation<? super Unit>, Object> $responseHandler;
        final /* synthetic */ HttpResponse $sideResponse;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(HttpResponse httpResponse, Function2<? super HttpResponse, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sideResponse = httpResponse;
            this.$responseHandler = function2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sideResponse, this.$responseHandler, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
        
            if (r11 == r0) goto L24;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L17
                if (r1 != r3) goto L11
                defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L66
                goto L5a
            L11:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r10)
                return r2
            L17:
                java.lang.Object r1 = r10.L$0
                to6 r1 = (defpackage.to6) r1
                defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L3c
                goto L37
            L1f:
                defpackage.hzg.W(r11)
                java.lang.Object r11 = r10.L$0
                to6 r11 = (defpackage.to6) r11
                kotlin.jvm.functions.Function2<io.ktor.client.statement.HttpResponse, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r10.$responseHandler
                io.ktor.client.statement.HttpResponse r5 = r10.$sideResponse
                ect r6 = defpackage.gct.c     // Catch: java.lang.Throwable -> L3c
                r10.L$0 = r11     // Catch: java.lang.Throwable -> L3c
                r10.label = r4     // Catch: java.lang.Throwable -> L3c
                java.lang.Object r11 = r1.invoke(r5, r10)     // Catch: java.lang.Throwable -> L3c
                if (r11 != r0) goto L37
                goto L59
            L37:
                kotlin.Unit r11 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L3c
                ect r11 = defpackage.gct.c     // Catch: java.lang.Throwable -> L3c
                goto L3e
            L3c:
                ect r11 = defpackage.gct.c
            L3e:
                io.ktor.client.statement.HttpResponse r11 = r10.$sideResponse
                io.ktor.utils.io.ByteReadChannel r4 = r11.getRawContent()
                boolean r11 = r4.isClosedForRead()
                if (r11 != 0) goto L68
                r10.L$0 = r2     // Catch: java.lang.Throwable -> L66
                r10.label = r3     // Catch: java.lang.Throwable -> L66
                r5 = 0
                r8 = 1
                r9 = 0
                r7 = r10
                java.lang.Object r11 = io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r4, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L66
                if (r11 != r0) goto L5a
            L59:
                return r0
            L5a:
                java.lang.Number r11 = (java.lang.Number) r11     // Catch: java.lang.Throwable -> L66
                long r10 = r11.longValue()     // Catch: java.lang.Throwable -> L66
                defpackage.o41.f(r10)     // Catch: java.lang.Throwable -> L66
                ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L66
                goto L68
            L66:
                ect r10 = defpackage.gct.c
            L68:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResponseObserverKt$ResponseObserver$2$1(Function1<? super HttpClientCall, Boolean> function1, ClientPluginBuilder<ResponseObserverConfig> clientPluginBuilder, Function2<? super HttpResponse, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ResponseObserverKt$ResponseObserver$2$1> continuation) {
        super(3, continuation);
        this.$filter = function1;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$responseHandler = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(AfterReceiveHook.Context context, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        ResponseObserverKt$ResponseObserver$2$1 responseObserverKt$ResponseObserver$2$1 = new ResponseObserverKt$ResponseObserver$2$1(this.$filter, this.$this_createClientPlugin, this.$responseHandler, continuation);
        responseObserverKt$ResponseObserver$2$1.L$0 = context;
        responseObserverKt$ResponseObserver$2$1.L$1 = httpResponse;
        return responseObserverKt$ResponseObserver$2$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ae, code lost:
    
        if (r6.proceedWith(r5, r10) == r0) goto L22;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L12
            defpackage.hzg.W(r11)
            goto Lb1
        L12:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r4
        L18:
            java.lang.Object r1 = r10.L$3
            to6 r1 = (defpackage.to6) r1
            java.lang.Object r3 = r10.L$2
            io.ktor.client.statement.HttpResponse r3 = (io.ktor.client.statement.HttpResponse) r3
            java.lang.Object r5 = r10.L$1
            io.ktor.client.statement.HttpResponse r5 = (io.ktor.client.statement.HttpResponse) r5
            java.lang.Object r6 = r10.L$0
            io.ktor.client.plugins.observer.AfterReceiveHook$Context r6 = (io.ktor.client.plugins.observer.AfterReceiveHook.Context) r6
            defpackage.hzg.W(r11)
            goto L94
        L2c:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r10.L$0
            r6 = r11
            io.ktor.client.plugins.observer.AfterReceiveHook$Context r6 = (io.ktor.client.plugins.observer.AfterReceiveHook.Context) r6
            java.lang.Object r11 = r10.L$1
            io.ktor.client.statement.HttpResponse r11 = (io.ktor.client.statement.HttpResponse) r11
            kotlin.jvm.functions.Function1<io.ktor.client.call.HttpClientCall, java.lang.Boolean> r1 = r10.$filter
            if (r1 == 0) goto L4f
            io.ktor.client.call.HttpClientCall r5 = r11.getCall()
            java.lang.Object r1 = r1.invoke(r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L4f
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L4f:
            io.ktor.utils.io.ByteReadChannel r1 = r11.getRawContent()
            kotlin.Pair r1 = io.ktor.util.ByteChannelsKt.split(r1, r11)
            java.lang.Object r5 = r1.b
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.io.ByteReadChannel) r5
            java.lang.Object r1 = r1.c
            io.ktor.utils.io.ByteReadChannel r1 = (io.ktor.utils.io.ByteReadChannel) r1
            io.ktor.client.call.HttpClientCall r7 = r11.getCall()
            io.ktor.client.call.HttpClientCall r1 = io.ktor.client.plugins.observer.DelegatedCallKt.wrapWithContent(r7, r1)
            io.ktor.client.statement.HttpResponse r1 = r1.getResponse()
            io.ktor.client.call.HttpClientCall r11 = r11.getCall()
            io.ktor.client.call.HttpClientCall r11 = io.ktor.client.plugins.observer.DelegatedCallKt.wrapWithContent(r11, r5)
            io.ktor.client.statement.HttpResponse r11 = r11.getResponse()
            io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.observer.ResponseObserverConfig> r5 = r10.$this_createClientPlugin
            io.ktor.client.HttpClient r5 = r5.getClient()
            r10.L$0 = r6
            r10.L$1 = r1
            r10.L$2 = r11
            r10.L$3 = r5
            r10.label = r3
            java.lang.Object r3 = io.ktor.client.plugins.observer.ResponseObserverContextJvmKt.getResponseObserverContext(r10)
            if (r3 != r0) goto L8e
            goto Lb0
        L8e:
            r9 = r3
            r3 = r11
            r11 = r9
            r9 = r5
            r5 = r1
            r1 = r9
        L94:
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1 r7 = new io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1
            kotlin.jvm.functions.Function2<io.ktor.client.statement.HttpResponse, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r10.$responseHandler
            r7.<init>(r3, r8, r4)
            defpackage.ln1.f0(r1, r11, r4, r7, r2)
            r10.L$0 = r4
            r10.L$1 = r4
            r10.L$2 = r4
            r10.L$3 = r4
            r10.label = r2
            java.lang.Object r10 = r6.proceedWith(r5, r10)
            if (r10 != r0) goto Lb1
        Lb0:
            return r0
        Lb1:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
