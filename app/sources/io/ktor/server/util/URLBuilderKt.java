package io.ktor.server.util;

import io.ktor.http.RequestConnectionPoint;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLProtocol;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.plugins.OriginConnectionPointKt;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\u000b\u001a\u00020\n2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\u000b\u0010\f\u001a2\u0010\u000b\u001a\u00020\n*\u00020\u00012\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lio/ktor/http/URLBuilder$Companion;", "Lio/ktor/server/application/ApplicationCall;", "call", "Lio/ktor/http/URLBuilder;", "createFromCall", "(Lio/ktor/http/URLBuilder$Companion;Lio/ktor/server/application/ApplicationCall;)Lio/ktor/http/URLBuilder;", "Lkotlin/Function1;", "", "Lr5c;", "block", "", RtspHeaders.Values.URL, "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "(Lio/ktor/server/application/ApplicationCall;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLBuilderKt {
    public static final URLBuilder createFromCall(URLBuilder.Companion companion, ApplicationCall applicationCall) {
        companion.getClass();
        applicationCall.getClass();
        RequestConnectionPoint origin = OriginConnectionPointKt.getOrigin(applicationCall.getRequest());
        URLBuilder uRLBuilder = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
        URLProtocol uRLProtocol = URLProtocol.INSTANCE.getByName().get(origin.getScheme());
        if (uRLProtocol == null) {
            uRLProtocol = new URLProtocol(origin.getScheme(), 0);
        }
        uRLBuilder.setProtocol(uRLProtocol);
        uRLBuilder.setHost(origin.getServerHost());
        uRLBuilder.setPort(origin.getServerPort());
        io.ktor.http.URLBuilderKt.setEncodedPath(uRLBuilder, ApplicationRequestPropertiesKt.path(applicationCall.getRequest()));
        uRLBuilder.getParameters().appendAll(applicationCall.getRequest().getQueryParameters());
        return uRLBuilder;
    }

    public static final String url(Function1<? super URLBuilder, Unit> function1) {
        function1.getClass();
        URLBuilder uRLBuilder = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
        function1.invoke(uRLBuilder);
        return uRLBuilder.buildString();
    }

    public static /* synthetic */ String url$default(ApplicationCall applicationCall, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<URLBuilder, Unit>() { // from class: io.ktor.server.util.URLBuilderKt.url.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((URLBuilder) obj2);
                    return Unit.a;
                }

                public final void invoke(URLBuilder uRLBuilder) {
                    uRLBuilder.getClass();
                }
            };
        }
        applicationCall.getClass();
        function1.getClass();
        URLBuilder uRLBuilderCreateFromCall = createFromCall(URLBuilder.INSTANCE, applicationCall);
        function1.invoke(uRLBuilderCreateFromCall);
        return uRLBuilderCreateFromCall.buildString();
    }

    public static final String url(ApplicationCall applicationCall, Function1<? super URLBuilder, Unit> function1) {
        applicationCall.getClass();
        function1.getClass();
        URLBuilder uRLBuilderCreateFromCall = createFromCall(URLBuilder.INSTANCE, applicationCall);
        function1.invoke(uRLBuilderCreateFromCall);
        return uRLBuilderCreateFromCall.buildString();
    }
}
