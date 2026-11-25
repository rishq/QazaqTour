package io.ktor.server.routing;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.OnCallContext;
import io.ktor.server.application.PipelineCall;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/OnCallContext;", "call", "Lio/ktor/server/application/PipelineCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.routing.IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1", f = "IgnoreTrailingSlash.kt", l = {}, m = "invokeSuspend")
public final class IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1 extends lwx implements y3e {
    /* synthetic */ Object L$0;
    int label;

    public IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1(Continuation<? super IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.y3e
    public final Object invoke(OnCallContext<Unit> onCallContext, PipelineCall pipelineCall, Continuation<? super Unit> continuation) {
        IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1 ignoreTrailingSlashKt$IgnoreTrailingSlash$1$1 = new IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1(continuation);
        ignoreTrailingSlashKt$IgnoreTrailingSlash$1$1.L$0 = pipelineCall;
        return ignoreTrailingSlashKt$IgnoreTrailingSlash$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        IgnoreTrailingSlashKt.setIgnoreTrailingSlash((PipelineCall) this.L$0, true);
        return Unit.a;
    }
}
