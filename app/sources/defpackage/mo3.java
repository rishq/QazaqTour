package defpackage;

import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.CreatePluginUtilsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mo3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ mo3(byte b, String str, Function1 function1) {
        this.b = b;
        this.c = str;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return BuildersKt.serverSentEventsSession_Mswn__c$lambda$18(this.c, this.d, (HttpRequestBuilder) obj);
            case 1:
                return BuildersKt.serverSentEvents_3bFjkrY$lambda$9(this.c, this.d, (HttpRequestBuilder) obj);
            case 2:
                return io.ktor.client.plugins.websocket.BuildersKt.webSocket$lambda$13(this.c, this.d, (HttpRequestBuilder) obj);
            case 3:
                return BuildersKt.serverSentEvents_pTj2aPc$lambda$22(this.c, this.d, (HttpRequestBuilder) obj);
            case 4:
                return BuildersKt.serverSentEventsSession_mY9Nd3A$lambda$5(this.c, this.d, (HttpRequestBuilder) obj);
            case 5:
                return io.ktor.client.plugins.websocket.BuildersKt.wss$lambda$18(this.c, this.d, (HttpRequestBuilder) obj);
            case 6:
                return io.ktor.client.plugins.websocket.BuildersKt.webSocketSession$lambda$6(this.c, this.d, (HttpRequestBuilder) obj);
            default:
                return CreatePluginUtilsKt.withConfig$lambda$9(this.c, this.d, (ApplicationCallPipeline) obj);
        }
    }
}
