package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p6 implements c7c {
    public final q6 a = new q6("audio/ac3");
    public final lop b = new lop(2786);
    public boolean c;

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        lop lopVar = this.b;
        int i = d7cVar.read(lopVar.a, 0, 2786);
        if (i == -1) {
            return -1;
        }
        lopVar.M(0);
        lopVar.L(i);
        boolean z = this.c;
        q6 q6Var = this.a;
        if (!z) {
            q6Var.o = 0L;
            this.c = true;
        }
        q6Var.a(lopVar);
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        ym8 ym8Var;
        int iD;
        lop lopVar = new lop(10);
        int i = 0;
        while (true) {
            ym8Var = (ym8) d7cVar;
            ym8Var.g(lopVar.a, 0, 10, false);
            lopVar.M(0);
            if (lopVar.C() != 4801587) {
                break;
            }
            lopVar.N(3);
            int iY = lopVar.y();
            i += iY + 10;
            ym8Var.a(iY, false);
        }
        ym8Var.g = 0;
        ym8Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ym8Var.g(lopVar.a, 0, 6, false);
            lopVar.M(0);
            if (lopVar.G() != 2935) {
                ym8Var.g = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ym8Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = lopVar.a;
                if (bArr.length < 6) {
                    iD = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iD = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iD = ta20.D((b & 192) >> 6, b & 63);
                }
                if (iD == -1) {
                    break;
                }
                ym8Var.a(iD - 6, false);
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.c = false;
        this.a.e();
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.a.g(e7cVar, new a010(0, 1));
        e7cVar.E();
        e7cVar.m(new yw2(-9223372036854775807L));
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
