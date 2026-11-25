package io.ktor.server.application;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a4e;
import defpackage.cxr;
import defpackage.gk;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.v4e;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.http.ContentType;
import io.ktor.server.application.debug.DebugPhaseNamesKt;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.request.ApplicationReceivePipeline;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@KtorDsl
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J¨\u0001\u0010\u001b\u001a\u00020\u0018\"\b\b\u0001\u0010\b*\u00020\u0001\"\u000e\b\u0002\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102$\u0010\u0015\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00028\u00020\u001223\u0010\u001a\u001a/\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0002\b\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ¨\u0001\u0010\u001d\u001a\u00020\u0018\"\b\b\u0001\u0010\b*\u00020\u0001\"\u000e\b\u0002\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102$\u0010\u0015\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00028\u00020\u001223\u0010\u001a\u001a/\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0002\b\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJB\u0010 \u001a\u00020\u001823\u0010\u001a\u001a/\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e¢\u0006\u0002\b\u0019¢\u0006\u0004\b \u0010!JH\u0010#\u001a\u00020\u001829\u0010\u001a\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b#\u0010$JH\u0010&\u001a\u00020\u001829\u0010\u001a\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b&\u0010$J)\u0010+\u001a\u00020\u0018\"\u0004\b\u0001\u0010'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\u0006\u0010*\u001a\u00028\u0001¢\u0006\u0004\b+\u0010,JB\u0010#\u001a\u00020\u001823\u0010\u001a\u001a/\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e¢\u0006\u0002\b\u0019¢\u0006\u0004\b#\u0010!JB\u0010&\u001a\u00020\u001823\u0010\u001a\u001a/\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e¢\u0006\u0002\b\u0019¢\u0006\u0004\b&\u0010!J\u000f\u0010/\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010.R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102R*\u00104\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00180\fj\u0002`30\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R*\u00109\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00010\fj\u0002`80\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u00107R*\u0010<\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00010\fj\u0002`;0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u00105\u001a\u0004\b=\u00107R*\u0010>\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00010\fj\u0002`;0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\b?\u00107R$\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030@0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u00105\u001a\u0004\bB\u00107R\u0014\u0010F\u001a\u00020C8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010I\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8 X \u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010Q\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010U\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lio/ktor/server/application/PluginBuilder;", "", "PluginConfig", "Lio/ktor/util/AttributeKey;", "Lio/ktor/server/application/PluginInstance;", Action.KEY_ATTRIBUTE, "<init>", "(Lio/ktor/util/AttributeKey;)V", "T", "Lio/ktor/server/application/CallContext;", "ContextT", "", "Lio/ktor/server/application/Interception;", "interceptions", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "", "handlerName", "Lkotlin/Function2;", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "contextInit", "Lkotlin/Function4;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "block", "onDefaultPhaseWithMessage", "(Ljava/util/List;Lio/ktor/util/pipeline/PipelinePhase;Ljava/lang/String;Lkotlin/jvm/functions/Function2;La4e;)V", "onDefaultPhase", "Lkotlin/Function3;", "Lio/ktor/server/application/OnCallContext;", DebugPhaseNamesKt.PHASE_ON_CALL, "(Ly3e;)V", "Lio/ktor/server/application/OnCallReceiveContext;", DebugPhaseNamesKt.PHASE_ON_CALL_RECEIVE, "(La4e;)V", "Lio/ktor/server/application/OnCallRespondContext;", DebugPhaseNamesKt.PHASE_ON_CALL_RESPOND, "HookHandler", "Lio/ktor/server/application/Hook;", "hook", "handler", "on", "(Lio/ktor/server/application/Hook;Ljava/lang/Object;)V", "newPhase$ktor_server_core", "()Lio/ktor/util/pipeline/PipelinePhase;", "newPhase", "Lio/ktor/util/AttributeKey;", "getKey$ktor_server_core", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/server/application/CallInterception;", "callInterceptions", "Ljava/util/List;", "getCallInterceptions$ktor_server_core", "()Ljava/util/List;", "Lio/ktor/server/application/ReceiveInterception;", "onReceiveInterceptions", "getOnReceiveInterceptions$ktor_server_core", "Lio/ktor/server/application/ResponseInterception;", "onResponseInterceptions", "getOnResponseInterceptions$ktor_server_core", "afterResponseInterceptions", "getAfterResponseInterceptions$ktor_server_core", "Lio/ktor/server/application/HookHandler;", "hooks", "getHooks$ktor_server_core", "Lio/ktor/server/application/Application;", "getApplication", "()Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "getPluginConfig", "()Ljava/lang/Object;", "pluginConfig", "Lio/ktor/server/application/ApplicationCallPipeline;", "getPipeline$ktor_server_core", "()Lio/ktor/server/application/ApplicationCallPipeline;", "pipeline", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/server/config/ApplicationConfig;", "getApplicationConfig", "()Lio/ktor/server/config/ApplicationConfig;", "applicationConfig", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PluginBuilder<PluginConfig> {
    private final List<Interception<Object>> afterResponseInterceptions;
    private final List<Interception<Unit>> callInterceptions;
    private final List<HookHandler<?>> hooks;
    private final AttributeKey<PluginInstance> key;
    private final List<Interception<Object>> onReceiveInterceptions;
    private final List<Interception<Object>> onResponseInterceptions;

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends v4e implements Function2<PluginConfig, PipelineContext<Unit, PipelineCall>, OnCallContext<PluginConfig>> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, OnCallContext.class, "<init>", "<init>(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final OnCallContext<PluginConfig> invoke(PluginConfig pluginconfig, PipelineContext<Unit, PipelineCall> pipelineContext) {
            pluginconfig.getClass();
            pipelineContext.getClass();
            return new OnCallContext<>(pluginconfig, pipelineContext);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCall$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "PluginConfig", "", "Lio/ktor/server/application/OnCallContext;", "call", "Lio/ktor/server/application/PipelineCall;", "<unused var>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onCall$2", f = "PluginBuilder.kt", l = {103}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements a4e {
        final /* synthetic */ y3e $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(y3e y3eVar, Continuation<? super AnonymousClass2> continuation) {
            super(4, continuation);
            this.$block = y3eVar;
        }

        @Override // defpackage.a4e
        public final Object invoke(OnCallContext<PluginConfig> onCallContext, PipelineCall pipelineCall, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, continuation);
            anonymousClass2.L$0 = onCallContext;
            anonymousClass2.L$1 = pipelineCall;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                OnCallContext onCallContext = (OnCallContext) this.L$0;
                PipelineCall pipelineCall = (PipelineCall) this.L$1;
                y3e y3eVar = this.$block;
                this.L$0 = null;
                this.label = 1;
                if (y3eVar.invoke(onCallContext, pipelineCall, this) == vo6Var) {
                    return vo6Var;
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

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCallReceive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C03991 extends v4e implements Function2<PluginConfig, PipelineContext<Object, PipelineCall>, OnCallReceiveContext<PluginConfig>> {
        public static final C03991 INSTANCE = new C03991();

        public C03991() {
            super(2, OnCallReceiveContext.class, "<init>", "<init>(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final OnCallReceiveContext<PluginConfig> invoke(PluginConfig pluginconfig, PipelineContext<Object, PipelineCall> pipelineContext) {
            pluginconfig.getClass();
            pipelineContext.getClass();
            return new OnCallReceiveContext<>(pluginconfig, pipelineContext);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCallReceive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "PluginConfig", "", "Lio/ktor/server/application/OnCallReceiveContext;", "call", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onCallReceive$2", f = "PluginBuilder.kt", l = {125}, m = "invokeSuspend")
    public static final class C04002 extends lwx implements a4e {
        final /* synthetic */ a4e $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04002(a4e a4eVar, Continuation<? super C04002> continuation) {
            super(4, continuation);
            this.$block = a4eVar;
        }

        @Override // defpackage.a4e
        public final Object invoke(OnCallReceiveContext<PluginConfig> onCallReceiveContext, PipelineCall pipelineCall, Object obj, Continuation<? super Unit> continuation) {
            C04002 c04002 = new C04002(this.$block, continuation);
            c04002.L$0 = onCallReceiveContext;
            c04002.L$1 = pipelineCall;
            c04002.L$2 = obj;
            return c04002.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                OnCallReceiveContext onCallReceiveContext = (OnCallReceiveContext) this.L$0;
                PipelineCall pipelineCall = (PipelineCall) this.L$1;
                Object obj2 = this.L$2;
                a4e a4eVar = this.$block;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (a4eVar.invoke(onCallReceiveContext, pipelineCall, obj2, this) == vo6Var) {
                    return vo6Var;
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

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCallReceive$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "PluginConfig", "", "Lio/ktor/server/application/OnCallReceiveContext;", "call", "Lio/ktor/server/application/PipelineCall;", "<unused var>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onCallReceive$3", f = "PluginBuilder.kt", l = {190}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements a4e {
        final /* synthetic */ y3e $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(y3e y3eVar, Continuation<? super AnonymousClass3> continuation) {
            super(4, continuation);
            this.$block = y3eVar;
        }

        @Override // defpackage.a4e
        public final Object invoke(OnCallReceiveContext<PluginConfig> onCallReceiveContext, PipelineCall pipelineCall, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, continuation);
            anonymousClass3.L$0 = onCallReceiveContext;
            anonymousClass3.L$1 = pipelineCall;
            return anonymousClass3.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                OnCallReceiveContext onCallReceiveContext = (OnCallReceiveContext) this.L$0;
                PipelineCall pipelineCall = (PipelineCall) this.L$1;
                y3e y3eVar = this.$block;
                this.L$0 = null;
                this.label = 1;
                if (y3eVar.invoke(onCallReceiveContext, pipelineCall, this) == vo6Var) {
                    return vo6Var;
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

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCallRespond$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C04011 extends v4e implements Function2<PluginConfig, PipelineContext<Object, PipelineCall>, OnCallRespondContext<PluginConfig>> {
        public static final C04011 INSTANCE = new C04011();

        public C04011() {
            super(2, OnCallRespondContext.class, "<init>", "<init>(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final OnCallRespondContext<PluginConfig> invoke(PluginConfig pluginconfig, PipelineContext<Object, PipelineCall> pipelineContext) {
            pluginconfig.getClass();
            pipelineContext.getClass();
            return new OnCallRespondContext<>(pluginconfig, pipelineContext);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onCallRespond$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "PluginConfig", "", "Lio/ktor/server/application/OnCallRespondContext;", "call", "Lio/ktor/server/application/PipelineCall;", "<unused var>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onCallRespond$2", f = "PluginBuilder.kt", l = {206}, m = "invokeSuspend")
    public static final class C04022 extends lwx implements a4e {
        final /* synthetic */ y3e $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04022(y3e y3eVar, Continuation<? super C04022> continuation) {
            super(4, continuation);
            this.$block = y3eVar;
        }

        @Override // defpackage.a4e
        public final Object invoke(OnCallRespondContext<PluginConfig> onCallRespondContext, PipelineCall pipelineCall, Object obj, Continuation<? super Unit> continuation) {
            C04022 c04022 = new C04022(this.$block, continuation);
            c04022.L$0 = onCallRespondContext;
            c04022.L$1 = pipelineCall;
            return c04022.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                OnCallRespondContext onCallRespondContext = (OnCallRespondContext) this.L$0;
                PipelineCall pipelineCall = (PipelineCall) this.L$1;
                y3e y3eVar = this.$block;
                this.L$0 = null;
                this.label = 1;
                if (y3eVar.invoke(onCallRespondContext, pipelineCall, this) == vo6Var) {
                    return vo6Var;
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

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onDefaultPhase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0005*\u0002H\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\n"}, d2 = {"<anonymous>", "", "ContextT", "Lio/ktor/server/application/CallContext;", "T", "", "call", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onDefaultPhase$1", f = "PluginBuilder.kt", l = {245}, m = "invokeSuspend")
    public static final class C04031 extends lwx implements a4e {
        final /* synthetic */ a4e $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04031(a4e a4eVar, Continuation<? super C04031> continuation) {
            super(4, continuation);
            this.$block = a4eVar;
        }

        /* JADX WARN: Incorrect types in method signature: (TContextT;Lio/ktor/server/application/PipelineCall;TT;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object; */
        @Override // defpackage.a4e
        public final Object invoke(CallContext callContext, PipelineCall pipelineCall, Object obj, Continuation continuation) {
            C04031 c04031 = new C04031(this.$block, continuation);
            c04031.L$0 = callContext;
            c04031.L$1 = pipelineCall;
            c04031.L$2 = obj;
            return c04031.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                CallContext callContext = (CallContext) this.L$0;
                PipelineCall pipelineCall = (PipelineCall) this.L$1;
                Object obj2 = this.L$2;
                a4e a4eVar = this.$block;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (a4eVar.invoke(callContext, pipelineCall, obj2, this) == vo6Var) {
                    return vo6Var;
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

    public PluginBuilder(AttributeKey<PluginInstance> attributeKey) {
        attributeKey.getClass();
        this.key = attributeKey;
        this.callInterceptions = new ArrayList();
        this.onReceiveInterceptions = new ArrayList();
        this.onResponseInterceptions = new ArrayList();
        this.afterResponseInterceptions = new ArrayList();
        this.hooks = new ArrayList();
    }

    private final <T, ContextT extends CallContext<PluginConfig>> void onDefaultPhase(List<Interception<T>> interceptions, PipelinePhase phase, String handlerName, Function2<? super PluginConfig, ? super PipelineContext<T, PipelineCall>, ? extends ContextT> contextInit, a4e block) {
        onDefaultPhaseWithMessage(interceptions, phase, handlerName, contextInit, new C04031(block, null));
    }

    private final <T, ContextT extends CallContext<PluginConfig>> void onDefaultPhaseWithMessage(List<Interception<T>> interceptions, PipelinePhase phase, String handlerName, Function2<? super PluginConfig, ? super PipelineContext<T, PipelineCall>, ? extends ContextT> contextInit, a4e block) {
        interceptions.add(new Interception<>(phase, new gk(phase, this, handlerName, block, contextInit, (byte) 15)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDefaultPhaseWithMessage$lambda$0(PipelinePhase pipelinePhase, PluginBuilder pluginBuilder, String str, a4e a4eVar, Function2 function2, Pipeline pipeline) {
        pipeline.getClass();
        pipeline.intercept(pipelinePhase, new PluginBuilder$onDefaultPhaseWithMessage$1$1(pluginBuilder, str, a4eVar, function2, null));
        return Unit.a;
    }

    public final List<Interception<Object>> getAfterResponseInterceptions$ktor_server_core() {
        return this.afterResponseInterceptions;
    }

    public abstract Application getApplication();

    public final ApplicationConfig getApplicationConfig() {
        return getEnvironment().getConfig();
    }

    public final List<Interception<Unit>> getCallInterceptions$ktor_server_core() {
        return this.callInterceptions;
    }

    public final ApplicationEnvironment getEnvironment() {
        return getPipeline$ktor_server_core().getEnvironment();
    }

    public final List<HookHandler<?>> getHooks$ktor_server_core() {
        return this.hooks;
    }

    public final AttributeKey<PluginInstance> getKey$ktor_server_core() {
        return this.key;
    }

    public final List<Interception<Object>> getOnReceiveInterceptions$ktor_server_core() {
        return this.onReceiveInterceptions;
    }

    public final List<Interception<Object>> getOnResponseInterceptions$ktor_server_core() {
        return this.onResponseInterceptions;
    }

    public abstract ApplicationCallPipeline getPipeline$ktor_server_core();

    public abstract PluginConfig getPluginConfig();

    public final PipelinePhase newPhase$ktor_server_core() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.key.getName());
        sb.append("Phase");
        cxr.b.getClass();
        sb.append(cxr.c.e());
        return new PipelinePhase(sb.toString());
    }

    public final <HookHandler> void on(Hook<HookHandler> hook, HookHandler handler) {
        hook.getClass();
        this.hooks.add(new HookHandler<>(hook, handler));
    }

    public final void onCall(y3e block) {
        block.getClass();
        onDefaultPhase(this.callInterceptions, ApplicationCallPipeline.INSTANCE.getPlugins(), DebugPhaseNamesKt.PHASE_ON_CALL, AnonymousClass1.INSTANCE, new AnonymousClass2(block, null));
    }

    public final void onCallReceive(a4e block) {
        block.getClass();
        onDefaultPhase(this.onReceiveInterceptions, ApplicationReceivePipeline.INSTANCE.getTransform(), DebugPhaseNamesKt.PHASE_ON_CALL_RECEIVE, C03991.INSTANCE, new C04002(block, null));
    }

    public final void onCallRespond(a4e block) {
        block.getClass();
        onDefaultPhase(this.onResponseInterceptions, ApplicationSendPipeline.INSTANCE.getTransform(), DebugPhaseNamesKt.PHASE_ON_CALL_RESPOND, C04011.INSTANCE, block);
    }

    public final void onCallRespond(y3e block) {
        block.getClass();
        onCallRespond(new C04022(block, null));
    }

    public final void onCallReceive(y3e block) {
        block.getClass();
        onCallReceive(new AnonymousClass3(block, null));
    }
}
