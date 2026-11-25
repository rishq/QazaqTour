package io.ktor.util;

import defpackage.ssw;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.InputKt;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lssw;", "Lio/ktor/utils/io/core/Input;", "Ljava/io/InputStream;", "asStream", "(Lssw;)Ljava/io/InputStream;", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InputJvmKt {
    public static final InputStream asStream(final ssw sswVar) {
        sswVar.getClass();
        return new InputStream() { // from class: io.ktor.util.InputJvmKt.asStream.1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws Exception {
                sswVar.close();
            }

            @Override // java.io.InputStream
            public int read(byte[] buffer, int offset, int length) {
                buffer.getClass();
                if (InputKt.getEndOfInput(sswVar)) {
                    return -1;
                }
                return InputKt.readAvailable(sswVar, buffer, offset, length);
            }

            @Override // java.io.InputStream
            public long skip(long count) {
                return ByteReadPacketKt.discard(sswVar, count);
            }

            @Override // java.io.InputStream
            public int read() {
                if (InputKt.getEndOfInput(sswVar)) {
                    return -1;
                }
                return sswVar.readByte();
            }
        };
    }
}
