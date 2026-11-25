package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dd20 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public static final long[] e = {128, 64, 32, 16, 8, 4, 2, 1};
    public final byte[] a;
    public boolean b;
    public int c;

    public dd20(byte b) {
        switch (b) {
            case 1:
                this.a = new byte[8];
                break;
            default:
                this.a = new byte[8];
                break;
        }
    }

    public static long a(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static long c(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~e[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public long b(d7c d7cVar, boolean z, boolean z2, int i) {
        int i2;
        boolean z3 = this.b;
        byte[] bArr = this.a;
        if (!z3) {
            if (!d7cVar.o(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & ((long) i3)) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.c = i2;
            if (i2 == -1) {
                k530.f("No valid varint length mask found");
                return 0L;
            }
            this.b = true;
        }
        int i5 = this.c;
        if (i5 > i) {
            this.b = false;
            return -2L;
        }
        if (i5 != 1) {
            d7cVar.readFully(bArr, 1, i5 - 1);
        }
        this.b = false;
        return a(bArr, this.c, z2);
    }

    public long d(ds30 ds30Var, boolean z, boolean z2, int i) {
        int i2;
        boolean z3 = this.b;
        byte[] bArr = this.a;
        if (!z3) {
            if (!ds30Var.A(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                i2 = i4 + 1;
                if ((e[i4] & ((long) i3)) != 0) {
                    break;
                }
                i4 = i2;
            }
            this.c = i2;
            if (i2 == -1) {
                k530.f("No valid varint length mask found");
                return 0L;
            }
            this.b = true;
        }
        int i5 = this.c;
        if (i5 > i) {
            this.b = false;
            return -2L;
        }
        if (i5 != 1) {
            ds30Var.D(bArr, 1, i5 - 1);
        }
        this.b = false;
        return c(bArr, this.c, z2);
    }
}
