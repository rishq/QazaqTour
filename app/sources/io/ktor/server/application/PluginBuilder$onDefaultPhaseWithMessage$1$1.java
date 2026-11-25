package io.ktor.server.application;

import defpackage.a4e;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.util.AttributeKey;
import io.ktor.util.debug.ContextUtilsKt;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "T", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.application.PluginBuilder$onDefaultPhaseWithMessage$1$1", f = "PluginBuilder.kt", l = {224}, m = "invokeSuspend")
public final class PluginBuilder$onDefaultPhaseWithMessage$1$1 extends lwx implements y3e {
    final /* synthetic */ a4e $block;
    final /* synthetic */ Function2<PluginConfig, PipelineContext<T, PipelineCall>, ContextT> $contextInit;
    final /* synthetic */ String $handlerName;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PluginBuilder<PluginConfig> this$0;

    /* JADX INFO: renamed from: io.ktor.server.application.PluginBuilder$onDefaultPhaseWithMessage$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PluginBuilder$onDefaultPhaseWithMessage$1$1$1", f = "PluginBuilder.kt", l = {225, 228, 230}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ PipelineContext<T, PipelineCall> $$this$intercept;
        final /* synthetic */ a4e $block;
        final /* synthetic */ Function2<PluginConfig, PipelineContext<T, PipelineCall>, ContextT> $contextInit;
        final /* synthetic */ String $handlerName;
        final /* synthetic */ AttributeKey<PluginInstance> $key;
        final /* synthetic */ PluginConfig $pluginConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AttributeKey<PluginInstance> attributeKey, String str, a4e a4eVar, Function2<? super PluginConfig, ? super PipelineContext<T, PipelineCall>, ? extends ContextT> function2, PluginConfig pluginconfig, PipelineContext<T, PipelineCall> pipelineContext, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$key = attributeKey;
            this.$handlerName = str;
            this.$block = a4eVar;
            this.$contextInit = function2;
            this.$pluginConfig = pluginconfig;
            this.$$this$intercept = pipelineContext;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$key, this.$handlerName, this.$block, this.$contextInit, this.$pluginConfig, this.$$this$intercept, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        
            if (io.ktor.server.application.debug.UtilsKt.ijDebugReportHandlerFinished(r7, r1, r6) == r0) goto L20;
         */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L13
                defpackage.hzg.W(r7)
                goto L6a
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r6)
                r6 = 0
                return r6
            L1a:
                defpackage.hzg.W(r7)
                goto L59
            L1e:
                defpackage.hzg.W(r7)
                goto L36
            L22:
                defpackage.hzg.W(r7)
                io.ktor.util.AttributeKey<io.ktor.server.application.PluginInstance> r7 = r6.$key
                java.lang.String r7 = r7.getName()
                java.lang.String r1 = r6.$handlerName
                r6.label = r4
                java.lang.Object r7 = io.ktor.server.application.debug.UtilsKt.ijDebugReportHandlerStarted(r7, r1, r6)
                if (r7 != r0) goto L36
                goto L69
            L36:
                a4e r7 = r6.$block
                kotlin.jvm.functions.Function2<PluginConfig, io.ktor.util.pipeline.PipelineContext<T, io.ktor.server.application.PipelineCall>, ContextT> r1 = r6.$contextInit
                PluginConfig r4 = r6.$pluginConfig
                io.ktor.util.pipeline.PipelineContext<T, io.ktor.server.application.PipelineCall> r5 = r6.$$this$intercept
                java.lang.Object r1 = r1.invoke(r4, r5)
                io.ktor.util.pipeline.PipelineContext<T, io.ktor.server.application.PipelineCall> r4 = r6.$$this$intercept
                java.lang.Object r4 = r4.getContext()
                io.ktor.server.application.PipelineCall r4 = (io.ktor.server.application.PipelineCall) r4
                io.ktor.util.pipeline.PipelineContext<T, io.ktor.server.application.PipelineCall> r5 = r6.$$this$intercept
                java.lang.Object r5 = r5.getSubject()
                r6.label = r3
                java.lang.Object r7 = r7.invoke(r1, r4, r5, r6)
                if (r7 != r0) goto L59
                goto L69
            L59:
                io.ktor.util.AttributeKey<io.ktor.server.application.PluginInstance> r7 = r6.$key
                java.lang.String r7 = r7.getName()
                java.lang.String r1 = r6.$handlerName
                r6.label = r2
                java.lang.Object r6 = io.ktor.server.application.debug.UtilsKt.ijDebugReportHandlerFinished(r7, r1, r6)
                if (r6 != r0) goto L6a
            L69:
                return r0
            L6a:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.application.PluginBuilder$onDefaultPhaseWithMessage$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PluginBuilder$onDefaultPhaseWithMessage$1$1(PluginBuilder<PluginConfig> pluginBuilder, String str, a4e a4eVar, Function2<? super PluginConfig, ? super PipelineContext<T, PipelineCall>, ? extends ContextT> function2, Continuation<? super PluginBuilder$onDefaultPhaseWithMessage$1$1> continuation) {
        super(3, continuation);
        this.this$0 = pluginBuilder;
        this.$handlerName = str;
        this.$block = a4eVar;
        this.$contextInit = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<T, PipelineCall> pipelineContext, T t, Continuation<? super Unit> continuation) {
        PluginBuilder$onDefaultPhaseWithMessage$1$1 pluginBuilder$onDefaultPhaseWithMessage$1$1 = new PluginBuilder$onDefaultPhaseWithMessage$1$1(this.this$0, this.$handlerName, this.$block, this.$contextInit, continuation);
        pluginBuilder$onDefaultPhaseWithMessage$1$1.L$0 = pipelineContext;
        return pluginBuilder$onDefaultPhaseWithMessage$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            AttributeKey<PluginInstance> key$ktor_server_core = this.this$0.getKey$ktor_server_core();
            Object pluginConfig = this.this$0.getPluginConfig();
            String name = key$ktor_server_core.getName();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(key$ktor_server_core, this.$handlerName, this.$block, this.$contextInit, pluginConfig, pipelineContext, null);
            this.label = 1;
            if (ContextUtilsKt.addToContextInDebugMode(name, anonymousClass1, this) == vo6Var) {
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
