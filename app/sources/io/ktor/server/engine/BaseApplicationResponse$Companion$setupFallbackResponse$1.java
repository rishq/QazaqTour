package io.ktor.server.engine;

import defpackage.lwx;
import defpackage.pf8;
import defpackage.y3e;
import io.ktor.server.application.PipelineCall;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1", f = "BaseApplicationResponse.kt", l = {349, 366}, m = "invokeSuspend")
public final class BaseApplicationResponse$Companion$setupFallbackResponse$1 extends lwx implements y3e {
    final /* synthetic */ boolean $inDevMode;
    final /* synthetic */ Logger $logger;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseApplicationResponse$Companion$setupFallbackResponse$1(Logger logger, boolean z, Continuation<? super BaseApplicationResponse$Companion$setupFallbackResponse$1> continuation) {
        super(3, continuation);
        this.$logger = logger;
        this.$inDevMode = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
        BaseApplicationResponse$Companion$setupFallbackResponse$1 baseApplicationResponse$Companion$setupFallbackResponse$1 = new BaseApplicationResponse$Companion$setupFallbackResponse$1(this.$logger, this.$inDevMode, continuation);
        baseApplicationResponse$Companion$setupFallbackResponse$1.L$0 = pipelineContext;
        return baseApplicationResponse$Companion$setupFallbackResponse$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r7 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r4.respondOutgoingContent(r5, r7) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.pipeline.PipelineContext] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [io.ktor.server.engine.BaseApplicationResponse] */
    /* JADX WARN: Type inference failed for: r4v15, types: [io.ktor.server.engine.BaseApplicationResponse] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L18
            if (r1 != r3) goto L12
            defpackage.hzg.W(r8)
            goto Lac
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r2
        L18:
            java.lang.Object r1 = r7.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L21
            goto Lac
        L21:
            r8 = move-exception
            goto L37
        L23:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L21
            r7.label = r4     // Catch: java.lang.Throwable -> L21
            java.lang.Object r7 = r1.proceed(r7)     // Catch: java.lang.Throwable -> L21
            if (r7 != r0) goto Lac
            goto Lab
        L37:
            java.lang.Object r4 = r1.getContext()
            io.ktor.server.application.PipelineCall r4 = (io.ktor.server.application.PipelineCall) r4
            boolean r4 = io.ktor.server.application.PipelineCallKt.isHandled(r4)
            if (r4 == 0) goto L46
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L46:
            org.slf4j.Logger r4 = r7.$logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Unhandled server error: \""
            r5.<init>(r6)
            java.lang.String r6 = r8.getMessage()
            r5.append(r6)
            r6 = 34
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.error(r5, r8)
            java.lang.Object r4 = r1.getContext()
            io.ktor.server.application.PipelineCall r4 = (io.ktor.server.application.PipelineCall) r4
            io.ktor.server.response.PipelineResponse r4 = r4.getResponse()
            boolean r5 = r4 instanceof io.ktor.server.engine.BaseApplicationResponse
            if (r5 == 0) goto L73
            io.ktor.server.engine.BaseApplicationResponse r4 = (io.ktor.server.engine.BaseApplicationResponse) r4
            goto L74
        L73:
            r4 = r2
        L74:
            if (r4 != 0) goto L8c
            java.lang.Object r4 = r1.getContext()
            io.ktor.server.application.PipelineCall r4 = (io.ktor.server.application.PipelineCall) r4
            io.ktor.util.Attributes r4 = r4.getAttributes()
            io.ktor.server.engine.BaseApplicationResponse$Companion r5 = io.ktor.server.engine.BaseApplicationResponse.INSTANCE
            io.ktor.util.AttributeKey r5 = r5.getEngineResponseAttributeKey()
            java.lang.Object r4 = r4.get(r5)
            io.ktor.server.engine.BaseApplicationResponse r4 = (io.ktor.server.engine.BaseApplicationResponse) r4
        L8c:
            boolean r5 = r7.$inDevMode
            if (r5 == 0) goto L9c
            io.ktor.server.engine.internal.ExceptionPageContent r5 = new io.ktor.server.engine.internal.ExceptionPageContent
            java.lang.Object r1 = r1.getContext()
            io.ktor.server.application.PipelineCall r1 = (io.ktor.server.application.PipelineCall) r1
            r5.<init>(r1, r8)
            goto La1
        L9c:
            io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1$content$1 r5 = new io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1$content$1
            r5.<init>()
        La1:
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r7 = r4.respondOutgoingContent(r5, r7)
            if (r7 != r0) goto Lac
        Lab:
            return r0
        Lac:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.BaseApplicationResponse$Companion$setupFallbackResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
