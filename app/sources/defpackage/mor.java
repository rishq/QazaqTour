package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mor {
    public final /* synthetic */ byte a;
    public final pvy b;
    public final lop c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public mor(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pvy(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new lop();
                break;
            default:
                this.b = new pvy(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new lop();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(lop lopVar) {
        int i = lopVar.b;
        if (lopVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        lopVar.k(bArr, 0, 9);
        lopVar.M(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return ((j2 & 3) << 13) | ((((long) bArr[1]) & 255) << 20) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
    }

    public final void a(d7c d7cVar) {
        byte b = this.a;
        lop lopVar = this.c;
        switch (b) {
            case 0:
                byte[] bArr = va20.b;
                lopVar.K(bArr.length, bArr);
                this.d = true;
                d7cVar.l();
                break;
            default:
                byte[] bArr2 = va20.b;
                lopVar.K(bArr2.length, bArr2);
                this.d = true;
                d7cVar.l();
                break;
        }
    }
}
