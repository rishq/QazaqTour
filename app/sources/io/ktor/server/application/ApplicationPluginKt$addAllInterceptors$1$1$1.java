package io.ktor.server.application;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.routing.RoutingPipelineCall;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "subject"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.application.ApplicationPluginKt$addAllInterceptors$1$1$1", f = "ApplicationPlugin.kt", l = {193}, m = "invokeSuspend")
public final class ApplicationPluginKt$addAllInterceptors$1$1$1 extends lwx implements y3e {
    final /* synthetic */ y3e $interceptor;
    final /* synthetic */ BaseRouteScopedPlugin<B, F> $plugin;
    final /* synthetic */ F $pluginInstance;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationPluginKt$addAllInterceptors$1$1$1(BaseRouteScopedPlugin<B, F> baseRouteScopedPlugin, F f, y3e y3eVar, Continuation<? super ApplicationPluginKt$addAllInterceptors$1$1$1> continuation) {
        super(3, continuation);
        this.$plugin = baseRouteScopedPlugin;
        this.$pluginInstance = f;
        this.$interceptor = y3eVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<TSubject, TContext> pipelineContext, TSubject tsubject, Continuation<? super Unit> continuation) {
        ApplicationPluginKt$addAllInterceptors$1$1$1 applicationPluginKt$addAllInterceptors$1$1$1 = new ApplicationPluginKt$addAllInterceptors$1$1$1(this.$plugin, this.$pluginInstance, this.$interceptor, continuation);
        applicationPluginKt$addAllInterceptors$1$1$1.L$0 = pipelineContext;
        applicationPluginKt$addAllInterceptors$1$1$1.L$1 = tsubject;
        return applicationPluginKt$addAllInterceptors$1$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            Object obj2 = this.L$1;
            Object context = pipelineContext.getContext();
            if ((context instanceof RoutingPipelineCall) && Intrinsics.f(RouteScopedPluginKt.findPluginInRoute(((RoutingPipelineCall) context).getRoute(), this.$plugin), this.$pluginInstance)) {
                y3e y3eVar = this.$interceptor;
                this.L$0 = null;
                this.label = 1;
                if (y3eVar.invoke(pipelineContext, obj2, this) == vo6Var) {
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
