package defpackage;

import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HttpMethod;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ko3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HttpMethod c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Function1 g;

    public /* synthetic */ ko3(HttpMethod httpMethod, String str, Integer num, String str2, Function1 function1, byte b) {
        this.b = b;
        this.c = httpMethod;
        this.d = str;
        this.e = num;
        this.f = str2;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return BuildersKt.webSocketSession$lambda$4(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
            default:
                return BuildersKt.webSocket$lambda$11(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
        }
    }
}
