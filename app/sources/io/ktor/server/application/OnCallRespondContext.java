package io.ktor.server.application;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yk6;
import io.ktor.server.response.ResponseTypeKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@KtorDsl
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0010\u001a\u00020\u000f2-\u0010\u000e\u001a)\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\b\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u00058\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/ktor/server/application/OnCallRespondContext;", "", "PluginConfig", "Lio/ktor/server/application/CallContext;", "pluginConfig", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", "Lkotlin/Function3;", "Lio/ktor/server/application/TransformBodyContext;", "Lkotlin/coroutines/Continuation;", "Lr5c;", "transform", "", "transformBody", "(Ly3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/pipeline/PipelineContext;", "getContext", "()Lio/ktor/util/pipeline/PipelineContext;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnCallRespondContext<PluginConfig> extends CallContext<PluginConfig> {
    private final PipelineContext<Object, PipelineCall> context;

    /* JADX INFO: renamed from: io.ktor.server.application.OnCallRespondContext$transformBody$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.OnCallRespondContext", f = "KtorCallContexts.kt", l = {102}, m = "transformBody")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OnCallRespondContext<PluginConfig> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OnCallRespondContext<PluginConfig> onCallRespondContext, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = onCallRespondContext;
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return this.this$0.transformBody(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnCallRespondContext(PluginConfig pluginconfig, PipelineContext<Object, PipelineCall> pipelineContext) {
        super(pluginconfig, pipelineContext);
        pluginconfig.getClass();
        pipelineContext.getClass();
        this.context = pipelineContext;
    }

    @Override // io.ktor.server.application.CallContext
    public PipelineContext<Object, PipelineCall> getContext() {
        return this.context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object transformBody(y3e y3eVar, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        PipelineContext<Object, PipelineCall> pipelineContext;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(objInvoke);
            Object transformBodyContext = new TransformBodyContext(ResponseTypeKt.getResponseType(getContext().getContext().getResponse()));
            PipelineContext<Object, PipelineCall> context = getContext();
            Object subject = getContext().getSubject();
            anonymousClass1.L$0 = context;
            anonymousClass1.label = 1;
            objInvoke = y3eVar.invoke(transformBodyContext, subject, anonymousClass1);
            if (objInvoke == obj) {
                return obj;
            }
            pipelineContext = context;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pipelineContext = (PipelineContext) anonymousClass1.L$0;
            hzg.W(objInvoke);
        }
        pipelineContext.setSubject(objInvoke);
        return Unit.a;
    }
}
