package defpackage;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelUtilsKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ir3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ByteChannel c;

    public /* synthetic */ ir3(ByteChannel byteChannel, byte b) {
        this.b = b;
        this.c = byteChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ByteChannel byteChannel = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                return ByteChannelUtilsKt.attachJob$lambda$0(byteChannel, th);
            case 1:
                return ByteReadChannelOperationsKt.reader$lambda$6$lambda$5(byteChannel, th);
            default:
                return ByteWriteChannelOperationsKt.writer$lambda$2$lambda$1(byteChannel, th);
        }
    }
}
