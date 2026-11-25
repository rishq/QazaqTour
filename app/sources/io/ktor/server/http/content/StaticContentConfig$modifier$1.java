package io.ktor.server.http.content;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.ApplicationCall;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Resource", "", "<unused var>", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.http.content.StaticContentConfig$modifier$1", f = "StaticContent.kt", l = {}, m = "invokeSuspend")
public final class StaticContentConfig$modifier$1 extends lwx implements y3e {
    int label;

    public StaticContentConfig$modifier$1(Continuation<? super StaticContentConfig$modifier$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.y3e
    public final Object invoke(Resource resource, ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
        return new StaticContentConfig$modifier$1(continuation).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            hzg.W(obj);
            return Unit.a;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
