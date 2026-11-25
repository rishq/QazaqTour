package defpackage;

import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lo3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Function1 g;

    public /* synthetic */ lo3(String str, String str2, Integer num, String str3, Function1 function1, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = num;
        this.f = str3;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return BuildersKt.serverSentEvents_1wIb_0I$lambda$7(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
            case 1:
                return BuildersKt.serverSentEventsSession_xEWcMm4$lambda$3(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
            case 2:
                return BuildersKt.serverSentEventsSession_tL6_L_A$lambda$16(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
            default:
                return BuildersKt.serverSentEvents_BqdlHlk$lambda$20(this.c, this.d, this.e, this.f, this.g, (HttpRequestBuilder) obj);
        }
    }
}
