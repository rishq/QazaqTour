package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r6 implements c7c {
    public final q6 a = new q6((byte) 1, 0, null, "audio/ac4");
    public final lop b = new lop(16384);
    public boolean c;

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        lop lopVar = this.b;
        int i = d7cVar.read(lopVar.a, 0, 16384);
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
        int i;
        lop lopVar = new lop(10);
        int i2 = 0;
        while (true) {
            ym8Var = (ym8) d7cVar;
            ym8Var.g(lopVar.a, 0, 10, false);
            lopVar.M(0);
            if (lopVar.C() != 4801587) {
                break;
            }
            lopVar.N(3);
            int iY = lopVar.y();
            i2 += iY + 10;
            ym8Var.a(iY, false);
        }
        ym8Var.g = 0;
        ym8Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ym8Var.g(lopVar.a, 0, 7, false);
            lopVar.M(0);
            int iG = lopVar.G();
            if (iG == 44096 || iG == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = lopVar.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iG == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    break;
                }
                ym8Var.a(i - 7, false);
            } else {
                ym8Var.g = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                ym8Var.a(i4, false);
                i3 = 0;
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
