package io.ktor.utils.io.jvm.nio;

import ch.qos.logback.core.CoreConstants;
import com.appsflyer.AppsFlyerProperties;
import defpackage.em3;
import defpackage.fbu;
import defpackage.nzr;
import defpackage.obv;
import defpackage.vaz;
import defpackage.waj;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/utils/io/jvm/nio/ReadableByteChannelSource;", "Lnzr;", "Ljava/nio/channels/ReadableByteChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/nio/channels/ReadableByteChannel;)V", "Lem3;", "sink", "", "byteCount", "readAtMostTo", "(Lem3;J)J", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/nio/channels/ReadableByteChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
class ReadableByteChannelSource implements nzr {
    private final ReadableByteChannel channel;

    public ReadableByteChannelSource(ReadableByteChannel readableByteChannel) {
        readableByteChannel.getClass();
        this.channel = readableByteChannel;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // defpackage.nzr
    public long readAtMostTo(em3 sink, long byteCount) throws IOException {
        sink.getClass();
        if (byteCount <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(byteCount, 2147483647L);
        obv obvVarF = sink.f(1);
        byte[] bArr = obvVarF.a;
        int i = obvVarF.c;
        int i2 = this.channel.read(ByteBuffer.wrap(bArr, i, Math.min(iMin, bArr.length - i)));
        int iMax = Math.max(i2, 0);
        if (iMax == 1) {
            obvVarF.c += iMax;
            sink.d += (long) iMax;
        } else {
            if (iMax < 0 || iMax > obvVarF.a()) {
                vaz.k(obvVarF.a(), fbu.o(iMax, "Invalid number of bytes written: ", ". Should be in 0.."));
                return 0L;
            }
            if (iMax != 0) {
                obvVarF.c += iMax;
                sink.d += (long) iMax;
            } else if (waj.U(obvVarF)) {
                sink.c();
            }
        }
        return i2;
    }

    public String toString() {
        return "ReadableByteChannelSource(" + this.channel + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
