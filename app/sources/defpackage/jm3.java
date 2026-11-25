package defpackage;

import io.ktor.network.sockets.CIOReaderKt;
import io.ktor.util.BufferViewJvmKt;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jm3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cls c;
    public final /* synthetic */ ReadableByteChannel d;

    public /* synthetic */ jm3(cls clsVar, ReadableByteChannel readableByteChannel, byte b) {
        this.b = b;
        this.c = clsVar;
        this.d = readableByteChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ReadableByteChannel readableByteChannel = this.d;
        cls clsVar = this.c;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        switch (b) {
            case 0:
                return BufferViewJvmKt.read$lambda$0(clsVar, readableByteChannel, byteBuffer);
            default:
                return CIOReaderKt.readFrom$lambda$0(clsVar, readableByteChannel, byteBuffer);
        }
    }
}
