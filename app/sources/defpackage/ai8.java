package defpackage;

import androidx.media3.common.a;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ai8 extends gm3 {
    public a d;
    public final nz6 e = new nz6((byte) 0);
    public ByteBuffer f;
    public boolean g;
    public long h;
    public ByteBuffer i;
    public final byte j;

    static {
        iqk.a("media3.decoder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ai8(int i) {
        this.j = i;
    }

    public void g() {
        this.c = 0;
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.i;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.g = false;
    }

    public final ByteBuffer h(int i) {
        byte b = this.j;
        if (b == 1) {
            return ByteBuffer.allocate(i);
        }
        if (b == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f;
        throw new DecoderInputBuffer$InsufficientCapacityException(fbu.e(byteBuffer == null ? 0 : byteBuffer.capacity(), i, "Buffer too small (", " < ", ")"));
    }

    public final void i(int i) {
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer == null) {
            this.f = h(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            this.f = byteBuffer;
            return;
        }
        ByteBuffer byteBufferH = h(i2);
        byteBufferH.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferH.put(byteBuffer);
        }
        this.f = byteBufferH;
    }

    public final void l() {
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.i;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
