package defpackage;

import android.util.Size;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sgf {
    public static final byte[] e = {0, 0, 1};
    public static final byte[] f = {0, 0, 1};
    public boolean a;
    public int b;
    public int c;
    public Serializable d;

    public Size a(dcg dcgVar) {
        int iX = dcgVar.x();
        Size size = (Size) dcgVar.b(dcg.F0, null);
        int i = this.c;
        int i2 = this.b;
        if (size != null) {
            int iF = doj.F(doj.P(iX), i2, 1 == i);
            if (iF == 90 || iF == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [byte[], java.io.Serializable] */
    public void b(byte[] bArr, int i, int i2) {
        if (this.a) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.d;
            int length = bArr2.length;
            int i4 = this.b + i3;
            Object obj = bArr2;
            if (length < i4) {
                ?? CopyOf = Arrays.copyOf(bArr2, i4 * 2);
                this.d = CopyOf;
                obj = CopyOf;
            }
            System.arraycopy(bArr, i, obj, this.b, i3);
            this.b += i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [byte[], java.io.Serializable] */
    public void c(byte[] bArr, int i, int i2) {
        if (this.a) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.d;
            int length = bArr2.length;
            int i4 = this.b + i3;
            Object obj = bArr2;
            if (length < i4) {
                ?? CopyOf = Arrays.copyOf(bArr2, i4 + i4);
                this.d = CopyOf;
                obj = CopyOf;
            }
            System.arraycopy(bArr, i, obj, this.b, i3);
            this.b += i3;
        }
    }
}
