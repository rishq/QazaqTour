package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oij {
    public int a;
    public long[] b;

    public oij(int i, byte b) {
        switch (b) {
            case 1:
                this.b = new long[i];
                break;
            default:
                this.b = new long[i];
                break;
        }
    }

    public void a(long j) {
        int i = this.a;
        long[] jArrCopyOf = this.b;
        if (i == jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i * 2);
            this.b = jArrCopyOf;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        jArrCopyOf[i2] = j;
    }

    public void b(long[] jArr) {
        int length = this.a + jArr.length;
        long[] jArrCopyOf = this.b;
        if (length > jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(jArrCopyOf.length * 2, length));
            this.b = jArrCopyOf;
        }
        System.arraycopy(jArr, 0, jArrCopyOf, this.a, jArr.length);
        this.a = length;
    }

    public long c(int i) {
        if (i >= 0 && i < this.a) {
            return this.b[i];
        }
        bwm.j(this.a, fbu.o(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public long d(int i) {
        if (i >= 0 && i < this.a) {
            return this.b[i];
        }
        wg3.m(d6e.l("Invalid index ", i, this.a, ", size is "));
        return 0L;
    }

    public void e(long j) {
        int i = this.a;
        long[] jArrCopyOf = this.b;
        if (i == jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i + i);
            this.b = jArrCopyOf;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        jArrCopyOf[i2] = j;
    }

    public void f(long[] jArr) {
        int i = this.a;
        int length = jArr.length;
        int i2 = i + length;
        long[] jArrCopyOf = this.b;
        int length2 = jArrCopyOf.length;
        if (i2 > length2) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(length2 + length2, i2));
            this.b = jArrCopyOf;
        }
        System.arraycopy(jArr, 0, jArrCopyOf, this.a, length);
        this.a = i2;
    }
}
