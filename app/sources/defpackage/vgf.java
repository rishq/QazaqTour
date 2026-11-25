package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vgf {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public long f;
    public long g;
    public final Object h;

    public /* synthetic */ vgf(Object obj) {
        this.h = obj;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.b) {
            int i3 = this.e;
            int i4 = (i + 1) - i3;
            if (i4 >= i2) {
                this.e = (i2 - i) + i3;
            } else {
                this.c = ((bArr[i4] & 192) >> 6) == 0;
                this.b = false;
            }
        }
    }

    public void b(int i, long j, boolean z) {
        ln1.F(this.g != -9223372036854775807L);
        if (this.d == 182 && z && this.a) {
            ((jbz) this.h).a(this.g, this.c ? 1 : 0, (int) (j - this.f), i, null);
        }
        if (this.d != 179) {
            this.f = j;
        }
    }

    public void c(byte[] bArr, int i, int i2) {
        if (this.b) {
            int i3 = this.e;
            int i4 = (i + 1) - i3;
            if (i4 >= i2) {
                this.e = (i2 - i) + i3;
            } else {
                this.c = ((bArr[i4] & 192) >> 6) == 0;
                this.b = false;
            }
        }
    }

    public void d(int i, long j, boolean z) {
        i150.f(this.g != -9223372036854775807L);
        if (this.d == 182 && z && this.a) {
            ((xs30) this.h).c(this.g, this.c ? 1 : 0, (int) (j - this.f), i, null);
        }
        if (this.d != 179) {
            this.f = j;
        }
    }
}
