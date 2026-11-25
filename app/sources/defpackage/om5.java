package defpackage;

import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.http.content.CompressedContentKt;
import io.ktor.http.content.OutgoingContent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class om5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OutgoingContent.ReadChannelContent c;

    public /* synthetic */ om5(OutgoingContent.ReadChannelContent readChannelContent, byte b) {
        this.b = b;
        this.c = readChannelContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        OutgoingContent.ReadChannelContent readChannelContent = this.c;
        switch (b) {
            case 0:
                return CompressedContentKt.compressed$lambda$0(readChannelContent);
            default:
                return OkHttpEngineKt.convertToOkHttpBody$lambda$3(readChannelContent);
        }
    }
}
