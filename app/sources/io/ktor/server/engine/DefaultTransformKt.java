package io.ktor.server.engine;

import ch.qos.logback.classic.Level;
import defpackage.ct10;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yk6;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.plugins.BadRequestException;
import io.ktor.server.request.ApplicationReceivePipeline;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.DeprecationKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a/\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a \u0010\u0012\u001a\u00020\u0011*\u00020\r2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\"\u001e\u0010\u0016\u001a\u00060\u0014j\u0002`\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"Lio/ktor/server/response/ApplicationSendPipeline;", "", "installDefaultTransformations", "(Lio/ktor/server/response/ApplicationSendPipeline;)V", "Lio/ktor/server/request/ApplicationReceivePipeline;", "(Lio/ktor/server/request/ApplicationReceivePipeline;)V", "R", "Lio/ktor/server/application/PipelineCall;", "call", "Lkotlin/Function0;", "block", "withContentType", "(Lio/ktor/server/application/PipelineCall;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "charset", "", "readText", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "getLOGGER", "()Lorg/slf4j/Logger;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformKt {
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.server.engine.DefaultTransform");

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "value"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$1", f = "DefaultTransform.kt", l = {ct10.CREATEDDATE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                OutgoingContent outgoingContentTransformDefaultContent = io.ktor.server.http.content.DefaultTransformKt.transformDefaultContent((PipelineCall) pipelineContext.getContext(), this.L$1);
                if (outgoingContentTransformDefaultContent != null) {
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(outgoingContentTransformDefaultContent, this) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$2", f = "DefaultTransform.kt", l = {46, 51, 57, 73, 77}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = pipelineContext;
            anonymousClass2.L$1 = obj;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0081  */
        /* JADX WARN: Code duplicated, block: B:60:0x016d  */
        /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
        
            if (r4 == r1) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0165, code lost:
        
            if (r4 == r1) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01be, code lost:
        
            if (r5.proceedWith(r4, r16) == r1) goto L62;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 525
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.DefaultTransformKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultTransformKt$installDefaultTransformations$3", f = "DefaultTransform.kt", l = {91, 92}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = pipelineContext;
            anonymousClass3.L$1 = obj;
            return anonymousClass3.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
        
            if (r1.proceedWith((java.lang.String) r9, r8) == r0) goto L30;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
                r8 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L18
                if (r1 != r3) goto L12
                defpackage.hzg.W(r9)
                goto L86
            L12:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r8)
                return r2
            L18:
                java.lang.Object r1 = r8.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                defpackage.hzg.W(r9)
                goto L79
            L20:
                defpackage.hzg.W(r9)
                java.lang.Object r9 = r8.L$0
                r1 = r9
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                java.lang.Object r9 = r8.L$1
                boolean r5 = r9 instanceof io.ktor.utils.io.ByteReadChannel
                if (r5 == 0) goto L31
                io.ktor.utils.io.ByteReadChannel r9 = (io.ktor.utils.io.ByteReadChannel) r9
                goto L32
            L31:
                r9 = r2
            L32:
                if (r9 != 0) goto L37
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            L37:
                java.lang.Object r5 = r1.getContext()
                io.ktor.server.application.PipelineCall r5 = (io.ktor.server.application.PipelineCall) r5
                io.ktor.util.reflect.TypeInfo r5 = io.ktor.server.application.PipelineCallKt.getReceiveType(r5)
                ceh r5 = r5.getType()
                java.lang.Class<java.lang.String> r6 = java.lang.String.class
                uos r7 = defpackage.tos.a
                ceh r6 = r7.b(r6)
                boolean r5 = kotlin.jvm.internal.Intrinsics.f(r5, r6)
                if (r5 != 0) goto L56
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            L56:
                java.lang.Object r5 = r1.getContext()
                io.ktor.server.application.PipelineCall r5 = (io.ktor.server.application.PipelineCall) r5
                java.lang.Object r6 = r1.getContext()     // Catch: io.ktor.http.BadContentTypeFormatException -> L89
                io.ktor.server.application.PipelineCall r6 = (io.ktor.server.application.PipelineCall) r6     // Catch: io.ktor.http.BadContentTypeFormatException -> L89
                io.ktor.server.request.PipelineRequest r6 = r6.getRequest()     // Catch: io.ktor.http.BadContentTypeFormatException -> L89
                java.nio.charset.Charset r5 = io.ktor.server.request.ApplicationRequestPropertiesKt.contentCharset(r6)     // Catch: io.ktor.http.BadContentTypeFormatException -> L89
                if (r5 != 0) goto L6e
                java.nio.charset.Charset r5 = kotlin.text.Charsets.UTF_8
            L6e:
                r8.L$0 = r1
                r8.label = r4
                java.lang.Object r9 = io.ktor.server.engine.DefaultTransformKt.readText(r9, r5, r8)
                if (r9 != r0) goto L79
                goto L85
            L79:
                java.lang.String r9 = (java.lang.String) r9
                r8.L$0 = r2
                r8.label = r3
                java.lang.Object r8 = r1.proceedWith(r9, r8)
                if (r8 != r0) goto L86
            L85:
                return r0
            L86:
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            L89:
                r8 = move-exception
                io.ktor.server.plugins.BadRequestException r9 = new io.ktor.server.plugins.BadRequestException
                io.ktor.server.request.PipelineRequest r0 = r5.getRequest()
                io.ktor.http.Headers r0 = r0.getHeaders()
                io.ktor.http.HttpHeaders r1 = io.ktor.http.HttpHeaders.INSTANCE
                java.lang.String r1 = r1.getContentType()
                java.lang.String r0 = r0.get(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Illegal Content-Type header format: "
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                r9.<init>(r0, r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.DefaultTransformKt.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.DefaultTransformKt$readText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.DefaultTransformKt", f = "DefaultTransform.kt", l = {114}, m = "readText")
    public static final class C04121 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04121(Continuation<? super C04121> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultTransformKt.readText(null, null, this);
        }
    }

    public static final Logger getLOGGER() {
        return LOGGER;
    }

    public static final void installDefaultTransformations(ApplicationReceivePipeline applicationReceivePipeline) throws InvalidPhaseException {
        applicationReceivePipeline.getClass();
        ApplicationReceivePipeline.Companion companion = ApplicationReceivePipeline.INSTANCE;
        applicationReceivePipeline.intercept(companion.getTransform(), new AnonymousClass2(null));
        PipelinePhase pipelinePhase = new PipelinePhase("AfterTransform");
        applicationReceivePipeline.insertPhaseAfter(companion.getTransform(), pipelinePhase);
        applicationReceivePipeline.intercept(pipelinePhase, new AnonymousClass3(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readText(ByteReadChannel byteReadChannel, Charset charset, Continuation<? super String> continuation) throws Exception {
        C04121 c04121;
        if (continuation instanceof C04121) {
            c04121 = (C04121) continuation;
            int i = c04121.label;
            if ((i & Level.ALL_INT) != 0) {
                c04121.label = i - Level.ALL_INT;
            } else {
                c04121 = new C04121(continuation);
            }
        } else {
            c04121 = new C04121(continuation);
        }
        Object remaining = c04121.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04121.label;
        if (i2 == 0) {
            hzg.W(remaining);
            c04121.L$0 = charset;
            c04121.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, Long.MAX_VALUE, c04121);
            if (remaining == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charset = (Charset) c04121.L$0;
            hzg.W(remaining);
        }
        ssw sswVar = (ssw) remaining;
        if (sswVar.x0()) {
            return "";
        }
        try {
            return (Intrinsics.f(charset, Charsets.UTF_8) || Intrinsics.f(charset, Charsets.c)) ? DeprecationKt.readText(sswVar) : DefaultTransformJvmKt.readTextWithCustomCharset(sswVar, charset);
        } finally {
            sswVar.close();
        }
    }

    public static final <R> R withContentType(PipelineCall pipelineCall, Function0<? extends R> function0) throws BadRequestException {
        pipelineCall.getClass();
        function0.getClass();
        try {
            return (R) function0.invoke();
        } catch (BadContentTypeFormatException e) {
            throw new BadRequestException("Illegal Content-Type header format: " + pipelineCall.getRequest().getHeaders().get(HttpHeaders.INSTANCE.getContentType()), e);
        }
    }

    public static final void installDefaultTransformations(ApplicationSendPipeline applicationSendPipeline) {
        applicationSendPipeline.getClass();
        applicationSendPipeline.intercept(ApplicationSendPipeline.INSTANCE.getRender(), new AnonymousClass1(null));
    }
}
