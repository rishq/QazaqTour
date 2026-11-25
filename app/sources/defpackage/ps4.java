package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ps4 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public Serializable d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public ps4(OutputStream outputStream, byte[] bArr) {
        this.a = (byte) 0;
        this.e = outputStream;
        this.d = bArr;
        this.c = 0;
        this.b = bArr.length;
    }

    public static int a(int i, int i2) {
        return c(i2) + h(i);
    }

    public static int b(int i, int i2) {
        return c(i2) + h(i);
    }

    public static int c(int i) {
        if (i >= 0) {
            return f(i);
        }
        return 10;
    }

    public static int d(int i, s4 s4Var) {
        return e(s4Var) + h(i);
    }

    public static int e(s4 s4Var) {
        int iC = s4Var.c();
        return f(iC) + iC;
    }

    public static int f(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int g(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int h(int i) {
        return f(i << 3);
    }

    public static ps4 k(OutputStream outputStream, int i) {
        return new ps4(outputStream, new byte[i]);
    }

    public void i() throws IOException {
        l();
    }

    public int j() {
        sce sceVar = (sce) this.e;
        String str = (String) this.d;
        if (sceVar == null) {
            return str.length();
        }
        return (sceVar.b - sceVar.d()) + (str.length() - (this.c - this.b));
    }

    public void l() throws IOException {
        ((OutputStream) this.e).write((byte[]) this.d, 0, this.c);
        this.c = 0;
    }

    public void m(int i, int i2, String str) {
        if (i > i2) {
            hmg.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            hmg.a("start must be non-negative, but was " + i);
        }
        sce sceVar = (sce) this.e;
        byte b = 0;
        if (sceVar == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            int i3 = i - iMin;
            cvt.E((String) this.d, cArr, 0, i3, i);
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            cvt.E((String) this.d, cArr, i4, i2, i5);
            cvt.E(str, cArr, iMin, 0, str.length());
            int length = str.length() + iMin;
            sce sceVar2 = new sce(b);
            sceVar2.b = iMax;
            sceVar2.e = cArr;
            sceVar2.c = length;
            sceVar2.d = i4;
            this.e = sceVar2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > sceVar.b - sceVar.d()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            m(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > sceVar.d()) {
            int iD = length2 - sceVar.d();
            int i9 = sceVar.b;
            do {
                i9 *= 2;
            } while (i9 - sceVar.b < iD);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) sceVar.e, 0, cArr2, 0, sceVar.c);
            int i10 = sceVar.b;
            int i11 = sceVar.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) sceVar.e, i11, cArr2, i13, (i12 + i11) - i11);
            sceVar.e = cArr2;
            sceVar.b = i9;
            sceVar.d = i13;
        }
        int i14 = sceVar.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) sceVar.e;
            System.arraycopy(cArr3, i8, cArr3, sceVar.d - i15, i15);
            sceVar.c = i7;
            sceVar.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iD2 = sceVar.d() + i7;
            int iD3 = sceVar.d() + i8;
            int i16 = sceVar.d;
            int i17 = iD2 - i16;
            char[] cArr4 = (char[]) sceVar.e;
            System.arraycopy(cArr4, i16, cArr4, sceVar.c, i17);
            i7 = sceVar.c + i17;
            sceVar.c = i7;
            sceVar.d = iD3;
        } else {
            sceVar.d = sceVar.d() + i8;
            sceVar.c = i7;
        }
        cvt.E(str, (char[]) sceVar.e, i7, 0, str.length());
        sceVar.c = str.length() + sceVar.c;
    }

    public void n(int i, int i2) throws IOException {
        z(i, 0);
        p(i2);
    }

    public void o(int i, int i2) throws IOException {
        z(i, 0);
        p(i2);
    }

    public void p(int i) throws IOException {
        if (i >= 0) {
            x(i);
        } else {
            y(i);
        }
    }

    public void q(int i, s4 s4Var) throws IOException {
        z(i, 2);
        r(s4Var);
    }

    public void r(s4 s4Var) throws IOException {
        x(s4Var.c());
        s4Var.f(this);
    }

    public void s(int i) throws IOException {
        byte b = (byte) i;
        if (this.c == this.b) {
            l();
        }
        byte[] bArr = (byte[]) this.d;
        int i2 = this.c;
        this.c = i2 + 1;
        bArr[i2] = b;
    }

    public void t(as3 as3Var) throws IOException {
        int size = as3Var.size();
        int i = this.b;
        int i2 = this.c;
        int i3 = i - i2;
        byte[] bArr = (byte[]) this.d;
        if (i3 >= size) {
            as3Var.k(0, i2, size, bArr);
            this.c += size;
            return;
        }
        as3Var.k(0, i2, i3, bArr);
        int i4 = size - i3;
        this.c = i;
        l();
        if (i4 <= i) {
            as3Var.k(i3, 0, i4, bArr);
            this.c = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.e;
        if (i3 < 0) {
            wg3.h(30, i3, "Source offset < 0: ");
            return;
        }
        if (i4 < 0) {
            wg3.h(23, i4, "Length < 0: ");
            return;
        }
        int i5 = i3 + i4;
        if (i5 > as3Var.size()) {
            wg3.h(39, i5, "Source end offset exceeded: ");
        } else if (i4 > 0) {
            as3Var.z(i3, outputStream, i4);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                sce sceVar = (sce) this.e;
                String str = (String) this.d;
                if (sceVar == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) sceVar.e, 0, sceVar.c);
                char[] cArr = (char[]) sceVar.e;
                int i = sceVar.d;
                sb.append(cArr, i, sceVar.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.b;
        int i2 = this.c;
        int i3 = i - i2;
        byte[] bArr2 = (byte[]) this.d;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i2, length);
            this.c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i2, i3);
        int i4 = length - i3;
        this.c = i;
        l();
        if (i4 > i) {
            ((OutputStream) this.e).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.c = i4;
        }
    }

    public void v(int i) throws IOException {
        s(i & 255);
        s((i >> 8) & 255);
        s((i >> 16) & 255);
        s((i >> 24) & 255);
    }

    public void w(long j) throws IOException {
        s(((int) j) & 255);
        s(((int) (j >> 8)) & 255);
        s(((int) (j >> 16)) & 255);
        s(((int) (j >> 24)) & 255);
        s(((int) (j >> 32)) & 255);
        s(((int) (j >> 40)) & 255);
        s(((int) (j >> 48)) & 255);
        s(((int) (j >> 56)) & 255);
    }

    public void x(int i) throws IOException {
        while ((i & (-128)) != 0) {
            s((i & ModuleDescriptor.MODULE_VERSION) | 128);
            i >>>= 7;
        }
        s(i);
    }

    public void y(long j) throws IOException {
        while (((-128) & j) != 0) {
            s((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128);
            j >>>= 7;
        }
        s((int) j);
    }

    public void z(int i, int i2) throws IOException {
        x((i << 3) | i2);
    }

    public /* synthetic */ ps4() {
        this.a = (byte) 1;
    }
}
