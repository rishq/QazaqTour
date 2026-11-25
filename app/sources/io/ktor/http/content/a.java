package io.ktor.http.content;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OutgoingContent c;

    public /* synthetic */ a(OutgoingContent outgoingContent, byte b) {
        this.b = b;
        this.c = outgoingContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        OutgoingContent outgoingContent = this.c;
        switch (b) {
            case 0:
                return CompressedReadChannelResponse.headers_delegate$lambda$2((CompressedReadChannelResponse) outgoingContent);
            default:
                return CompressedWriteChannelResponse.headers_delegate$lambda$2((CompressedWriteChannelResponse) outgoingContent);
        }
    }
}
