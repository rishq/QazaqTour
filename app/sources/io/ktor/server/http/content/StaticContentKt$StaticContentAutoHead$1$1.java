package io.ktor.server.http.content;

import defpackage.a4e;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.hooks.ResponseBodyReadyForSend;
import io.ktor.util.AttributeKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/hooks/ResponseBodyReadyForSend$Context;", "call", "Lio/ktor/server/application/ApplicationCall;", "content", "Lio/ktor/http/content/OutgoingContent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.http.content.StaticContentKt$StaticContentAutoHead$1$1", f = "StaticContent.kt", l = {}, m = "invokeSuspend")
public final class StaticContentKt$StaticContentAutoHead$1$1 extends lwx implements a4e {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public StaticContentKt$StaticContentAutoHead$1$1(Continuation<? super StaticContentKt$StaticContentAutoHead$1$1> continuation) {
        super(4, continuation);
    }

    @Override // defpackage.a4e
    public final Object invoke(ResponseBodyReadyForSend.Context context, ApplicationCall applicationCall, OutgoingContent outgoingContent, Continuation<? super Unit> continuation) {
        StaticContentKt$StaticContentAutoHead$1$1 staticContentKt$StaticContentAutoHead$1$1 = new StaticContentKt$StaticContentAutoHead$1$1(continuation);
        staticContentKt$StaticContentAutoHead$1$1.L$0 = context;
        staticContentKt$StaticContentAutoHead$1$1.L$1 = applicationCall;
        staticContentKt$StaticContentAutoHead$1$1.L$2 = outgoingContent;
        return staticContentKt$StaticContentAutoHead$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        ResponseBodyReadyForSend.Context context = (ResponseBodyReadyForSend.Context) this.L$0;
        ApplicationCall applicationCall = (ApplicationCall) this.L$1;
        final OutgoingContent outgoingContent = (OutgoingContent) this.L$2;
        if (!Intrinsics.f(applicationCall.getRequest().getLocal().getMethod(), HttpMethod.INSTANCE.getHead())) {
            k530.f("Check failed.");
            return null;
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom().cancel(null);
        }
        context.transformBodyTo(new OutgoingContent.NoContent(outgoingContent) { // from class: io.ktor.server.http.content.StaticContentKt$StaticContentAutoHead$1$HeadResponse
            private final OutgoingContent original;

            {
                outgoingContent.getClass();
                this.original = outgoingContent;
            }

            @Override // io.ktor.http.content.OutgoingContent
            public Long getContentLength() {
                return this.original.getContentLength();
            }

            @Override // io.ktor.http.content.OutgoingContent
            public ContentType getContentType() {
                return this.original.getContentType();
            }

            @Override // io.ktor.http.content.OutgoingContent
            public Headers getHeaders() {
                return this.original.getHeaders();
            }

            public final OutgoingContent getOriginal() {
                return this.original;
            }

            @Override // io.ktor.http.content.OutgoingContent
            public <T> T getProperty(AttributeKey<T> key) {
                key.getClass();
                return (T) this.original.getProperty(key);
            }

            @Override // io.ktor.http.content.OutgoingContent
            public HttpStatusCode getStatus() {
                return this.original.getStatus();
            }

            @Override // io.ktor.http.content.OutgoingContent
            public <T> void setProperty(AttributeKey<T> key, T value) {
                key.getClass();
                this.original.setProperty(key, value);
            }
        });
        return Unit.a;
    }
}
