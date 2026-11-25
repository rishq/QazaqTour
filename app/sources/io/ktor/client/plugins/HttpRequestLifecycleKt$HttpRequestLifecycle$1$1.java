package io.ktor.client.plugins;

import defpackage.ct10;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yrx;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\n"}, d2 = {"<anonymous>", "", "request", "Lio/ktor/client/request/HttpRequestBuilder;", "proceed", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.HttpRequestLifecycleKt$HttpRequestLifecycle$1$1", f = "HttpRequestLifecycle.kt", l = {ct10.FEATUREAUDIENCES_FIELD_NUMBER}, m = "invokeSuspend")
public final class HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 extends lwx implements y3e {
    final /* synthetic */ ClientPluginBuilder<Unit> $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(ClientPluginBuilder<Unit> clientPluginBuilder, Continuation<? super HttpRequestLifecycleKt$HttpRequestLifecycle$1$1> continuation) {
        super(3, continuation);
        this.$this_createClientPlugin = clientPluginBuilder;
    }

    @Override // defpackage.y3e
    public final Object invoke(HttpRequestBuilder httpRequestBuilder, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 httpRequestLifecycleKt$HttpRequestLifecycle$1$1 = new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(this.$this_createClientPlugin, continuation);
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$0 = httpRequestBuilder;
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$1 = function1;
        return httpRequestLifecycleKt$HttpRequestLifecycle$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        le5 le5Var;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            le5Var = (le5) this.L$0;
            try {
                hzg.W(obj);
                ((n7h) le5Var).f0();
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                try {
                    ((n7h) le5Var).g0(th);
                    throw th;
                } catch (Throwable th2) {
                    ((n7h) le5Var).f0();
                    throw th2;
                }
            }
        }
        hzg.W(obj);
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$0;
        Function1 function1 = (Function1) this.L$1;
        yrx yrxVar = new yrx(httpRequestBuilder.getExecutionContext());
        CoroutineContext.Element element = this.$this_createClientPlugin.getClient().getCoroutineContext().get(hct.j);
        element.getClass();
        HttpRequestLifecycleKt.attachToClientEngineJob(yrxVar, (m7h) element);
        try {
            httpRequestBuilder.setExecutionContext$ktor_client_core(yrxVar);
            this.L$0 = yrxVar;
            this.label = 1;
            if (function1.invoke(this) == vo6Var) {
                return vo6Var;
            }
            le5Var = yrxVar;
            ((n7h) le5Var).f0();
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            le5Var = yrxVar;
            ((n7h) le5Var).g0(th);
            throw th;
        }
    }
}
