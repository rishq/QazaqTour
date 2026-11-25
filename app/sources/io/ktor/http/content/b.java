package io.ktor.http.content;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ b(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zHeaders_delegate$lambda$2$lambda$1$lambda$0;
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (this.b) {
            case 0:
                zHeaders_delegate$lambda$2$lambda$1$lambda$0 = CompressedReadChannelResponse.headers_delegate$lambda$2$lambda$1$lambda$0(str, str2);
                break;
            default:
                zHeaders_delegate$lambda$2$lambda$1$lambda$0 = CompressedWriteChannelResponse.headers_delegate$lambda$2$lambda$1$lambda$0(str, str2);
                break;
        }
        return Boolean.valueOf(zHeaders_delegate$lambda$2$lambda$1$lambda$0);
    }
}
