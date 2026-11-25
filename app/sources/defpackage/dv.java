package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dv implements c7c {
    public final lop c;
    public final xb4 d;
    public e7c e;
    public long f;
    public boolean h;
    public boolean i;
    public final ev a = new ev(true, null, 0, "audio/mp4a-latm", (byte) 0);
    public final lop b = new lop(2048);
    public long g = -1;

    public dv(int i) {
        lop lopVar = new lop(10);
        this.c = lopVar;
        byte[] bArr = lopVar.a;
        this.d = new xb4(bArr, bArr.length, (byte) 1);
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        this.e.getClass();
        d7cVar.getLength();
        lop lopVar = this.b;
        int i = d7cVar.read(lopVar.a, 0, 2048);
        boolean z = i == -1;
        if (!this.i) {
            this.e.m(new yw2(-9223372036854775807L));
            this.i = true;
        }
        if (z) {
            return -1;
        }
        lopVar.M(0);
        lopVar.L(i);
        boolean z2 = this.h;
        ev evVar = this.a;
        if (!z2) {
            evVar.q = this.f;
            this.h = true;
        }
        evVar.a(lopVar);
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        lop lopVar;
        int i = 0;
        while (true) {
            lopVar = this.c;
            d7cVar.J(lopVar.a, 0, 10);
            lopVar.M(0);
            if (lopVar.C() != 4801587) {
                break;
            }
            lopVar.N(3);
            int iY = lopVar.y();
            i += iY + 10;
            d7cVar.r(iY);
        }
        d7cVar.l();
        d7cVar.r(i);
        if (this.g == -1) {
            this.g = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            ym8 ym8Var = (ym8) d7cVar;
            ym8Var.g(lopVar.a, 0, 2, false);
            lopVar.M(0);
            if ((lopVar.G() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ym8Var.g(lopVar.a, 0, 4, false);
                xb4 xb4Var = this.d;
                xb4Var.m(14);
                int iG = xb4Var.g(13);
                if (iG <= 6) {
                    i4++;
                    ym8Var.g = 0;
                    ym8Var.a(i4, false);
                } else {
                    ym8Var.a(iG - 6, false);
                    i3 += iG;
                }
            } else {
                i4++;
                ym8Var.g = 0;
                ym8Var.a(i4, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.h = false;
        this.a.e();
        this.f = j2;
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.e = e7cVar;
        this.a.g(e7cVar, new a010(0, 1));
        e7cVar.E();
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
