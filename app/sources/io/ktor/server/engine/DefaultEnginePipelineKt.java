package io.ktor.server.engine;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapView;
import defpackage.ceh;
import defpackage.ct10;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yk6;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.DuplicatePluginException;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.engine.internal.ApplicationUtilsJvmKt;
import io.ktor.server.logging.LoggingKt;
import io.ktor.server.plugins.BadRequestException;
import io.ktor.server.plugins.NotFoundException;
import io.ktor.server.plugins.PayloadTooLargeException;
import io.ktor.server.plugins.UnsupportedMediaTypeException;
import io.ktor.util.cio.ChannelIOException;
import io.ktor.util.logging.LoggerKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r\u001a \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012\u001a \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u00020\u000b*\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/server/config/ApplicationConfig;", "config", "", "developmentMode", "Lio/ktor/server/engine/EnginePipeline;", "defaultEnginePipeline", "(Lio/ktor/server/config/ApplicationConfig;Z)Lio/ktor/server/engine/EnginePipeline;", "Lio/ktor/server/application/ApplicationCall;", "call", "", "error", "", "handleFailure", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logError", "cause", "Lio/ktor/http/HttpStatusCode;", "defaultExceptionStatusCode", "(Ljava/lang/Throwable;)Lio/ktor/http/HttpStatusCode;", "statusCode", "tryRespondError", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/HttpStatusCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/application/ApplicationEnvironment;", "logFailure", "(Lio/ktor/server/application/ApplicationEnvironment;Lio/ktor/server/application/ApplicationCall;Ljava/lang/Throwable;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultEnginePipelineKt {

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1", f = "DefaultEnginePipeline.kt", l = {129, 44, ct10.SUBSCRIPTIONTIER_FIELD_NUMBER, 44, 41, 44, 44}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @pf8(c = "io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1$1", f = "DefaultEnginePipeline.kt", l = {}, m = "invokeSuspend")
        public static final class C00511 extends lwx implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ PipelineContext<Unit, PipelineCall> $$this$intercept;
            final /* synthetic */ ChannelIOException $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00511(PipelineContext<Unit, PipelineCall> pipelineContext, ChannelIOException channelIOException, Continuation<? super C00511> continuation) {
                super(1, continuation);
                this.$$this$intercept = pipelineContext;
                this.$error = channelIOException;
            }

            @Override // defpackage.x23
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00511(this.$$this$intercept, this.$error, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C00511) create(continuation)).invokeSuspend(Unit.a);
            }

            @Override // defpackage.x23
            public final Object invokeSuspend(Object obj) {
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                DefaultEnginePipelineKt.logFailure(this.$$this$intercept.getContext().getApplication().getEnvironment(), this.$$this$intercept.getContext(), this.$error);
                return Unit.a;
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00af A[Catch: all -> 0x0115, PHI: r3 r5
  0x00af: PHI (r3v16 io.ktor.util.pipeline.PipelineContext) = (r3v20 io.ktor.util.pipeline.PipelineContext), (r3v21 io.ktor.util.pipeline.PipelineContext) binds: [B:38:0x00ab, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r5v12 ??) = 
  (r9v30 'this' ?? I:io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1 A[IMMUTABLE_TYPE, THIS])
  (r5v13 ??)
 binds: [B:38:0x00ab, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0115, blocks: (B:9:0x0017, B:40:0x00af, B:48:0x00f6, B:30:0x0074), top: B:60:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00f6 A[Catch: all -> 0x0115, PHI: r3 r5
  0x00f6: PHI (r3v11 io.ktor.util.pipeline.PipelineContext) = (r3v24 io.ktor.util.pipeline.PipelineContext), (r3v25 io.ktor.util.pipeline.PipelineContext) binds: [B:46:0x00f3, B:18:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r5v9 ??) = 
  (r9v33 'this' ?? I:io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1 A[IMMUTABLE_TYPE, THIS])
  (r5v10 ??)
 binds: [B:46:0x00f3, B:18:0x0035] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0115, blocks: (B:9:0x0017, B:40:0x00af, B:48:0x00f6, B:30:0x0074), top: B:60:0x0005 }] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r3, 0, r9, 1, null) == r1) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cb, code lost:
        
            if (r9 == r1) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0112, code lost:
        
            if (r9 == r1) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0133, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r2, 0, r5, 1, null) == r1) goto L55;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15, types: [io.ktor.util.pipeline.PipelineContext] */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23 */
        /* JADX WARN: Type inference failed for: r5v1, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v9, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r9v0, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r9v28 */
        /* JADX WARN: Type inference failed for: r9v29 */
        /* JADX WARN: Type inference failed for: r9v30, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1] */
        /* JADX WARN: Type inference failed for: r9v31, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1] */
        /* JADX WARN: Type inference failed for: r9v32, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1] */
        /* JADX WARN: Type inference failed for: r9v33, types: [io.ktor.server.engine.DefaultEnginePipelineKt$defaultEnginePipeline$1] */
        /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Throwable] */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.DefaultEnginePipelineKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultEnginePipelineKt$handleFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultEnginePipelineKt", f = "DefaultEnginePipeline.kt", l = {59, MapView.DEFAULT_FPS}, m = "handleFailure")
    public static final class C04101 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04101(Continuation<? super C04101> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultEnginePipelineKt.handleFailure(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultEnginePipelineKt$logError$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultEnginePipelineKt$logError$2", f = "DefaultEnginePipeline.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ApplicationCall $call;
        final /* synthetic */ Throwable $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ApplicationCall applicationCall, Throwable th, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$call = applicationCall;
            this.$error = th;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$call, this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            DefaultEnginePipelineKt.logFailure(this.$call.getApplication().getEnvironment(), this.$call, this.$error);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultEnginePipelineKt$tryRespondError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultEnginePipelineKt", f = "DefaultEnginePipeline.kt", l = {128}, m = "tryRespondError")
    public static final class C04111 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C04111(Continuation<? super C04111> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultEnginePipelineKt.tryRespondError(null, null, this);
        }
    }

    public static final EnginePipeline defaultEnginePipeline(ApplicationConfig applicationConfig, boolean z) throws DuplicatePluginException {
        applicationConfig.getClass();
        EnginePipeline enginePipeline = new EnginePipeline(z);
        ApplicationUtilsJvmKt.configureShutdownUrl(applicationConfig, enginePipeline);
        enginePipeline.intercept(EnginePipeline.INSTANCE.getCall(), new AnonymousClass1(null));
        return enginePipeline;
    }

    public static final HttpStatusCode defaultExceptionStatusCode(Throwable th) {
        th.getClass();
        if (th instanceof BadRequestException) {
            return HttpStatusCode.INSTANCE.getBadRequest();
        }
        if (th instanceof NotFoundException) {
            return HttpStatusCode.INSTANCE.getNotFound();
        }
        if (th instanceof UnsupportedMediaTypeException) {
            return HttpStatusCode.INSTANCE.getUnsupportedMediaType();
        }
        if (th instanceof PayloadTooLargeException) {
            return HttpStatusCode.INSTANCE.getPayloadTooLarge();
        }
        if ((th instanceof TimeoutException) || (th instanceof TimeoutCancellationException)) {
            return HttpStatusCode.INSTANCE.getGatewayTimeout();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (tryRespondError(r6, r7, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object handleFailure(io.ktor.server.application.ApplicationCall r6, java.lang.Throwable r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.server.engine.DefaultEnginePipelineKt.C04101
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.server.engine.DefaultEnginePipelineKt$handleFailure$1 r0 = (io.ktor.server.engine.DefaultEnginePipelineKt.C04101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.engine.DefaultEnginePipelineKt$handleFailure$1 r0 = new io.ktor.server.engine.DefaultEnginePipelineKt$handleFailure$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L67
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r6 = r0.L$0
            io.ktor.server.application.ApplicationCall r6 = (io.ktor.server.application.ApplicationCall) r6
            defpackage.hzg.W(r8)
            goto L4e
        L3e:
            defpackage.hzg.W(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = logError(r6, r7, r0)
            if (r8 != r1) goto L4e
            goto L66
        L4e:
            io.ktor.http.HttpStatusCode r7 = defaultExceptionStatusCode(r7)
            if (r7 != 0) goto L5a
            io.ktor.http.HttpStatusCode$Companion r7 = io.ktor.http.HttpStatusCode.INSTANCE
            io.ktor.http.HttpStatusCode r7 = r7.getInternalServerError()
        L5a:
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r6 = tryRespondError(r6, r7, r0)
            if (r6 != r1) goto L67
        L66:
            return r1
        L67:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.DefaultEnginePipelineKt.handleFailure(io.ktor.server.application.ApplicationCall, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object logError(ApplicationCall applicationCall, Throwable th, Continuation<? super Unit> continuation) {
        Object objWithMDCBlock = LoggingKt.getMdcProvider(applicationCall.getApplication()).withMDCBlock(applicationCall, new AnonymousClass2(applicationCall, th, null), continuation);
        return objWithMDCBlock == vo6.COROUTINE_SUSPENDED ? objWithMDCBlock : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logFailure(ApplicationEnvironment applicationEnvironment, ApplicationCall applicationCall, Throwable th) {
        String logString;
        try {
            try {
                Object status = applicationCall.getResponse().getStatus();
                if (status == null) {
                    status = "Unhandled";
                }
                try {
                    logString = LoggingKt.toLogString(applicationCall.getRequest());
                } catch (Throwable th2) {
                    logString = "(request error: " + th2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                }
                String str = status + ": " + logString + ". Exception " + tos.a.b(th.getClass()) + ": " + th.getMessage();
                if (!(th instanceof CancellationException) && !(th instanceof ClosedChannelException) && !(th instanceof ChannelIOException) && !(th instanceof IOException) && !(th instanceof BadRequestException) && !(th instanceof NotFoundException) && !(th instanceof PayloadTooLargeException) && !(th instanceof UnsupportedMediaTypeException)) {
                    applicationEnvironment.getLog().error(status + ": " + logString, th);
                    return;
                }
                applicationEnvironment.getLog().debug(str, th);
            } catch (OutOfMemoryError unused) {
                ApplicationUtilsJvmKt.printError("OutOfMemoryError: ");
                ApplicationUtilsJvmKt.printError(th.getMessage());
                ApplicationUtilsJvmKt.printError("\n");
            }
        } catch (OutOfMemoryError unused2) {
            LoggerKt.error(applicationEnvironment.getLog(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object tryRespondError(ApplicationCall applicationCall, HttpStatusCode httpStatusCode, Continuation<? super Unit> continuation) {
        C04111 c04111;
        if (continuation instanceof C04111) {
            c04111 = (C04111) continuation;
            int i = c04111.label;
            if ((i & Level.ALL_INT) != 0) {
                c04111.label = i - Level.ALL_INT;
            } else {
                c04111 = new C04111(continuation);
            }
        } else {
            c04111 = new C04111(continuation);
        }
        Object obj = c04111.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = c04111.label;
        fgh fghVarB = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ceh cehVarB = tos.a.b(HttpStatusCode.class);
                try {
                    fghVarB = tos.b(HttpStatusCode.class);
                } catch (Throwable unused) {
                }
                TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
                c04111.label = 1;
                if (applicationCall.respond(httpStatusCode, typeInfo, c04111) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (BaseApplicationResponse.ResponseAlreadySentException unused2) {
        }
        return Unit.a;
    }
}
