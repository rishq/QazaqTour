package io.ktor.server.http;

import ch.qos.logback.classic.spi.CallerData;
import defpackage.yyq;
import io.ktor.http.Parameters;
import io.ktor.http.QueryKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.response.ApplicationResponse;
import io.ktor.server.response.DefaultResponsePushBuilder;
import io.ktor.server.response.ResponsePushBuilder;
import io.ktor.server.response.UseHttp2Push;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0004\u0010\t\u001a,\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0002\b\fH\u0007¢\u0006\u0004\b\u0004\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "", "pathAndQuery", "", "push", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;)V", "encodedPath", "Lio/ktor/http/Parameters;", "encodedParameters", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Lio/ktor/http/Parameters;)V", "Lkotlin/Function1;", "Lio/ktor/server/response/ResponsePushBuilder;", "Lr5c;", "block", "(Lio/ktor/server/application/ApplicationCall;Lkotlin/jvm/functions/Function1;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PushKt {
    @UseHttp2Push
    public static final void push(ApplicationCall applicationCall, String str) {
        applicationCall.getClass();
        str.getClass();
        int iR = StringsKt.R(str, CallerData.NA, 0, false, 6);
        Pair pair = iR == -1 ? new Pair(str, "") : new Pair(str.substring(0, iR), str.substring(iR + 1));
        push(applicationCall, (String) pair.b, QueryKt.parseQueryString$default((String) pair.c, 0, 0, false, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit push$lambda$1(String str, Parameters parameters, ResponsePushBuilder responsePushBuilder) {
        responsePushBuilder.getClass();
        URLBuilderKt.setEncodedPath(responsePushBuilder.getUrl(), str);
        responsePushBuilder.getUrl().getEncodedParameters().clear();
        responsePushBuilder.getUrl().getEncodedParameters().appendAll(parameters);
        return Unit.a;
    }

    @UseHttp2Push
    public static final void push(ApplicationCall applicationCall, Function1<? super ResponsePushBuilder, Unit> function1) {
        applicationCall.getClass();
        function1.getClass();
        ApplicationResponse response = applicationCall.getResponse();
        DefaultResponsePushBuilder defaultResponsePushBuilder = new DefaultResponsePushBuilder(applicationCall);
        function1.invoke(defaultResponsePushBuilder);
        response.push(defaultResponsePushBuilder);
    }

    @UseHttp2Push
    public static final void push(ApplicationCall applicationCall, String str, Parameters parameters) {
        applicationCall.getClass();
        str.getClass();
        parameters.getClass();
        push(applicationCall, new yyq(str, parameters, (byte) 5));
    }
}
