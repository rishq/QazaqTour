package defpackage;

import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.BuildersJvmKt;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jo3 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ jo3(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj;
        switch (this.b) {
            case 0:
                return BuildersJvmKt.patch$lambda$8(httpRequestBuilder);
            case 1:
                return BuildersJvmKt.head$lambda$12(httpRequestBuilder);
            case 2:
                return BuildersJvmKt.prepareRequest$lambda$16(httpRequestBuilder);
            case 3:
                return BuildersJvmKt.post$lambda$4(httpRequestBuilder);
            case 4:
                return BuildersJvmKt.prepareHead$lambda$28(httpRequestBuilder);
            case 5:
                return BuildersJvmKt.get$lambda$2(httpRequestBuilder);
            case 6:
                return BuildersKt.webSocket$lambda$10(httpRequestBuilder);
            case 7:
                return BuildersKt.wss$lambda$17(httpRequestBuilder);
            case 8:
                return BuildersKt.wss$lambda$19(httpRequestBuilder);
            case 9:
                return BuildersKt.ws$lambda$14(httpRequestBuilder);
            case 10:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_BqdlHlk$lambda$19(httpRequestBuilder);
            case 11:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_Mswn__c$lambda$17(httpRequestBuilder);
            case 12:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_3bFjkrY$lambda$8(httpRequestBuilder);
            case 13:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_1wIb_0I$lambda$6(httpRequestBuilder);
            case 14:
                return io.ktor.client.plugins.sse.BuildersKt.sse_tL6_L_A$lambda$12(httpRequestBuilder);
            case 15:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_pTj2aPc$lambda$21(httpRequestBuilder);
            case 16:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_Mswn__c$lambda$24(httpRequestBuilder);
            case 17:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_tL6_L_A$lambda$15(httpRequestBuilder);
            case 18:
                return io.ktor.client.plugins.sse.BuildersKt.sse_Q9yt8Vw$lambda$26(httpRequestBuilder);
            case 19:
                return io.ktor.client.plugins.sse.BuildersKt.sse_BAHpl2s$lambda$25(httpRequestBuilder);
            case 20:
                return BuildersKt.webSocketSession$lambda$5(httpRequestBuilder);
            case 21:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_xEWcMm4$lambda$2(httpRequestBuilder);
            case 22:
                return BuildersKt.webSocket$lambda$12(httpRequestBuilder);
            case 23:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_xEWcMm4$lambda$10(httpRequestBuilder);
            case 24:
                return BuildersKt.ws$lambda$15(httpRequestBuilder);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_tL6_L_A$lambda$23(httpRequestBuilder);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return io.ktor.client.plugins.sse.BuildersKt.sse_Mswn__c$lambda$13(httpRequestBuilder);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return BuildersKt.webSocketSession$lambda$3(httpRequestBuilder);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_mY9Nd3A$lambda$11(httpRequestBuilder);
            default:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_mY9Nd3A$lambda$4(httpRequestBuilder);
        }
    }
}
