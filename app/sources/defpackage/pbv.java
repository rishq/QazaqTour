package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pbv {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public pbv f;
    public pbv g;

    public pbv(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final pbv a() {
        pbv pbvVar = this.f;
        if (pbvVar == this) {
            pbvVar = null;
        }
        pbv pbvVar2 = this.g;
        pbvVar2.getClass();
        pbvVar2.f = this.f;
        pbv pbvVar3 = this.f;
        pbvVar3.getClass();
        pbvVar3.g = this.g;
        this.f = null;
        this.g = null;
        return pbvVar;
    }

    public final void b(pbv pbvVar) {
        pbvVar.getClass();
        pbvVar.g = this;
        pbvVar.f = this.f;
        pbv pbvVar2 = this.f;
        pbvVar2.getClass();
        pbvVar2.g = pbvVar;
        this.f = pbvVar;
    }

    public final pbv c() {
        this.d = true;
        return new pbv(this.a, this.b, this.c, true, false);
    }

    public final void d(pbv pbvVar, int i) {
        pbvVar.getClass();
        byte[] bArr = pbvVar.a;
        if (!pbvVar.e) {
            k530.f("only owner can write");
            return;
        }
        int i2 = pbvVar.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (pbvVar.d) {
                qfu.e();
                return;
            }
            int i4 = pbvVar.b;
            if (i3 - i4 > 8192) {
                qfu.e();
                return;
            }
            t52.e(bArr, 0, i4, i2, bArr);
            i2 = pbvVar.c - pbvVar.b;
            pbvVar.c = i2;
            pbvVar.b = 0;
        }
        int i5 = this.b;
        t52.e(this.a, i2, i5, i5 + i, bArr);
        pbvVar.c += i;
        this.b += i;
    }

    public pbv() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
