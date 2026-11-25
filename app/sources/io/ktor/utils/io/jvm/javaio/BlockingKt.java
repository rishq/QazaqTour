package io.ktor.utils.io.jvm.javaio;

import defpackage.cn1;
import defpackage.m7h;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lm7h;", "parent", "Ljava/io/InputStream;", "toInputStream", "(Lio/ktor/utils/io/ByteReadChannel;Lm7h;)Ljava/io/InputStream;", "Lio/ktor/utils/io/ByteWriteChannel;", "Ljava/io/OutputStream;", "toOutputStream", "(Lio/ktor/utils/io/ByteWriteChannel;)Ljava/io/OutputStream;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BlockingKt {
    public static final InputStream toInputStream(final ByteReadChannel byteReadChannel, m7h m7hVar) {
        byteReadChannel.getClass();
        return new InputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt.toInputStream.1
            private final void blockingWait() {
                cn1.e0(new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null));
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ByteReadChannelKt.cancel(byteReadChannel);
            }

            @Override // java.io.InputStream
            public int read(byte[] b, int off, int len) {
                b.getClass();
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                if (byteReadChannel.getReadBuffer().x0()) {
                    blockingWait();
                }
                int iZ0 = byteReadChannel.getReadBuffer().z0(b, off, Math.min(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel), len) + off);
                if (iZ0 >= 0) {
                    return iZ0;
                }
                return byteReadChannel.isClosedForRead() ? -1 : 0;
            }

            @Override // java.io.InputStream
            public int read() {
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                if (byteReadChannel.getReadBuffer().x0()) {
                    blockingWait();
                }
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                return byteReadChannel.getReadBuffer().readByte() & 255;
            }
        };
    }

    public static /* synthetic */ InputStream toInputStream$default(ByteReadChannel byteReadChannel, m7h m7hVar, int i, Object obj) {
        if ((i & 1) != 0) {
            m7hVar = null;
        }
        return toInputStream(byteReadChannel, m7hVar);
    }

    public static final OutputStream toOutputStream(final ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return new OutputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt.toOutputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                cn1.e0(new BlockingKt$toOutputStream$1$close$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
                cn1.e0(new BlockingKt$toOutputStream$1$flush$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream
            public void write(byte[] b, int off, int len) {
                b.getClass();
                cn1.e0(new BlockingKt$toOutputStream$1$write$2(byteWriteChannel, b, off, len, null));
            }

            @Override // java.io.OutputStream
            public void write(int b) {
                cn1.e0(new BlockingKt$toOutputStream$1$write$1(byteWriteChannel, b, null));
            }
        };
    }
}
