package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l3q implements b010 {
    public final f0a a;
    public final xb4 b = new xb4(new byte[10], 10, (byte) 1);
    public int c = 0;
    public int d;
    public pvy e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public l3q(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override // defpackage.b010
    public final void a(int i, lop lopVar) {
        long jB;
        this.e.getClass();
        int i2 = i & 1;
        int i3 = -1;
        int i4 = 2;
        f0a f0aVar = this.a;
        if (i2 != 0) {
            int i5 = this.c;
            if (i5 != 0 && i5 != 1) {
                if (i5 == 2) {
                    sm30.I("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i5 != 3) {
                        ea20.q();
                        return;
                    }
                    if (this.j != -1) {
                        sm30.I("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    f0aVar.j();
                }
            }
            if (lopVar.c == 0) {
                f0aVar.f();
            }
            this.c = 1;
            this.d = 0;
        }
        int i6 = i;
        while (lopVar.a() > 0) {
            int i7 = this.c;
            if (i7 != 0) {
                xb4 xb4Var = this.b;
                if (i7 != 1) {
                    if (i7 == i4) {
                        if (c(lopVar, xb4Var.b, Math.min(10, this.i)) && c(lopVar, null, this.i)) {
                            xb4Var.m(0);
                            if (this.f) {
                                xb4Var.o(4);
                                long jG = ((long) xb4Var.g(3)) << 30;
                                xb4Var.o(1);
                                long jG2 = ((long) (xb4Var.g(15) << 15)) | jG;
                                xb4Var.o(1);
                                long jG3 = jG2 | ((long) xb4Var.g(15));
                                xb4Var.o(1);
                                if (!this.h && this.g) {
                                    xb4Var.o(4);
                                    long jG4 = ((long) xb4Var.g(3)) << 30;
                                    xb4Var.o(1);
                                    long jG5 = jG4 | ((long) (xb4Var.g(15) << 15));
                                    xb4Var.o(1);
                                    long jG6 = jG5 | ((long) xb4Var.g(15));
                                    xb4Var.o(1);
                                    this.e.b(jG6);
                                    this.h = true;
                                }
                                jB = this.e.b(jG3);
                            } else {
                                jB = -9223372036854775807L;
                            }
                            i6 |= this.k ? 4 : 0;
                            f0aVar.k(i6, jB);
                            this.c = 3;
                            this.d = 0;
                        }
                    } else {
                        if (i7 != 3) {
                            ea20.q();
                            return;
                        }
                        int iA = lopVar.a();
                        int i8 = this.j;
                        int i9 = i8 == i3 ? 0 : iA - i8;
                        if (i9 > 0) {
                            iA -= i9;
                            lopVar.L(lopVar.b + iA);
                        }
                        f0aVar.a(lopVar);
                        int i10 = this.j;
                        if (i10 != i3) {
                            int i11 = i10 - iA;
                            this.j = i11;
                            if (i11 == 0) {
                                f0aVar.j();
                                this.c = 1;
                                this.d = 0;
                            }
                        }
                    }
                } else if (c(lopVar, xb4Var.b, 9)) {
                    this.c = d() ? 2 : 0;
                    this.d = 0;
                }
            } else {
                lopVar.N(lopVar.a());
            }
            i3 = -1;
            i4 = 2;
        }
    }

    @Override // defpackage.b010
    public final void b(pvy pvyVar, e7c e7cVar, a010 a010Var) {
        this.e = pvyVar;
        this.a.g(e7cVar, a010Var);
    }

    public final boolean c(lop lopVar, byte[] bArr, int i) {
        int iMin = Math.min(lopVar.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            lopVar.N(iMin);
        } else {
            lopVar.k(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    public final boolean d() {
        xb4 xb4Var = this.b;
        xb4Var.m(0);
        int iG = xb4Var.g(24);
        if (iG != 1) {
            cy3.q(iG, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        xb4Var.o(8);
        int iG2 = xb4Var.g(16);
        xb4Var.o(5);
        this.k = xb4Var.f();
        xb4Var.o(2);
        this.f = xb4Var.f();
        this.g = xb4Var.f();
        xb4Var.o(6);
        int iG3 = xb4Var.g(8);
        this.i = iG3;
        if (iG2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (iG2 - 3) - iG3;
        this.j = i;
        if (i < 0) {
            sm30.I("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override // defpackage.b010
    public final void e() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.e();
    }
}
