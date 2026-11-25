package defpackage;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f1b extends FilterOutputStream {
    public final DataOutputStream b;
    public ByteOrder c;

    public f1b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.b = new DataOutputStream(outputStream);
        this.c = byteOrder;
    }

    public final void a(ByteOrder byteOrder) {
        this.c = byteOrder;
    }

    public final void b(int i) throws IOException {
        this.b.write(i);
    }

    public final void c(long j) throws IOException {
        if (j <= 4294967295L) {
            writeInt((int) j);
        } else {
            k530.l("val is larger than the maximum value of a 32-bit unsigned integer");
        }
    }

    public final void e(int i) throws IOException {
        if (i <= 65535) {
            s0((short) i);
        } else {
            k530.l("val is larger than the maximum value of a 16-bit unsigned integer");
        }
    }

    public final void s0(short s) throws IOException {
        ByteOrder byteOrder = this.c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.b;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(s & Http2CodecUtil.MAX_UNSIGNED_BYTE);
            dataOutputStream.write((s >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((s >>> 8) & 255);
            dataOutputStream.write(s & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.b.write(bArr);
    }

    public final void writeInt(int i) throws IOException {
        ByteOrder byteOrder = this.c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.b;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(i & 255);
            dataOutputStream.write((i >>> 8) & 255);
            dataOutputStream.write((i >>> 16) & 255);
            dataOutputStream.write((i >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((i >>> 24) & 255);
            dataOutputStream.write((i >>> 16) & 255);
            dataOutputStream.write((i >>> 8) & 255);
            dataOutputStream.write(i & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.b.write(bArr, i, i2);
    }
}
