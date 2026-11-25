package defpackage;

import io.ktor.client.plugins.observer.DelegatedCall;
import io.ktor.client.plugins.observer.DelegatedResponse;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yt8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ByteReadChannel c;

    public /* synthetic */ yt8(ByteReadChannel byteReadChannel, byte b) {
        this.b = b;
        this.c = byteReadChannel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ByteReadChannel byteReadChannel = this.c;
        switch (b) {
            case 0:
                return DelegatedCall._init_$lambda$0(byteReadChannel);
            default:
                return DelegatedResponse._init_$lambda$0(byteReadChannel);
        }
    }
}
