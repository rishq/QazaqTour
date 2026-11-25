package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ah60 extends OutputStream {
    public static final byte[] f = new byte[0];
    public int c;
    public int e;
    public final ArrayList b = new ArrayList();
    public byte[] d = new byte[128];

    public final synchronized bh60 a() {
        try {
            int i = this.e;
            byte[] bArr = this.d;
            if (i >= bArr.length) {
                this.b.add(new xg60(this.d));
                this.d = f;
            } else if (i > 0) {
                this.b.add(new xg60(Arrays.copyOf(bArr, i)));
            }
            this.c += this.e;
            this.e = 0;
        } catch (Throwable th) {
            throw th;
        }
        return bh60.z(this.b);
    }

    public final void b(int i) {
        this.b.add(new xg60(this.d));
        int length = this.c + this.d.length;
        this.c = length;
        this.d = new byte[Math.max(128, Math.max(i, length >>> 1))];
        this.e = 0;
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.c + this.e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.d;
        int length = bArr2.length;
        int i3 = this.e;
        int i4 = length - i3;
        if (i2 <= i4) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i4);
        int i5 = i2 - i4;
        b(i5);
        System.arraycopy(bArr, i + i4, this.d, 0, i5);
        this.e = i5;
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        try {
            if (this.e == this.d.length) {
                b(1);
            }
            byte[] bArr = this.d;
            int i2 = this.e;
            this.e = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }
}
