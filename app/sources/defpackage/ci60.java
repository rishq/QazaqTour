package defpackage;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ci60 extends InputStream {
    public Iterator b;
    public ByteBuffer c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public byte[] h;
    public int i;
    public long j;

    public final void a(int i) {
        int i2 = this.f + i;
        this.f = i2;
        if (i2 == this.c.limit()) {
            b();
        }
    }

    public final boolean b() {
        this.e++;
        Iterator it = this.b;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.c = byteBuffer;
        this.f = byteBuffer.position();
        if (this.c.hasArray()) {
            this.g = true;
            this.h = this.c.array();
            this.i = this.c.arrayOffset();
            return true;
        }
        this.g = false;
        this.j = cj60.c.a.getLong(this.c, cj60.g);
        this.h = null;
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (this.e == this.d) {
            return -1;
        }
        int iLimit = this.c.limit();
        int i3 = this.f;
        int i4 = iLimit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.g) {
            System.arraycopy(this.h, i3 + this.i, bArr, i, i2);
            a(i2);
            return i2;
        }
        int iPosition = this.c.position();
        this.c.position(this.f);
        this.c.get(bArr, i, i2);
        this.c.position(iPosition);
        a(i2);
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.e == this.d) {
            return -1;
        }
        if (this.g) {
            int i = this.h[this.f + this.i] & 255;
            a(1);
            return i;
        }
        int iK = cj60.c.k(((long) this.f) + this.j) & 255;
        a(1);
        return iK;
    }
}
