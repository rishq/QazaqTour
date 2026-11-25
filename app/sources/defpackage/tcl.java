package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tcl implements f0a, zy30 {
    public final String a;
    public final int b;
    public final String c;
    public String d;
    public byte e;
    public int f;
    public boolean g;
    public boolean h;
    public long i;
    public int j;
    public long k;
    public final Object l;
    public final Object m;
    public Object n;

    public tcl(byte b, int i, String str, String str2) {
        switch (b) {
            case 1:
                this.e = (byte) 0;
                rd50 rd50Var = new rd50(4);
                this.l = rd50Var;
                rd50Var.a[0] = -1;
                this.m = new ucl();
                this.k = -9223372036854775807L;
                this.a = str;
                this.b = i;
                this.c = str2;
                break;
            default:
                this.e = (byte) 0;
                lop lopVar = new lop(4);
                this.l = lopVar;
                lopVar.a[0] = -1;
                this.m = new ucl();
                this.k = -9223372036854775807L;
                this.a = str;
                this.b = i;
                this.c = str2;
                break;
        }
    }

    @Override // defpackage.f0a
    public void a(lop lopVar) {
        lop lopVar2 = (lop) this.l;
        ((jbz) this.n).getClass();
        while (lopVar.a() > 0) {
            byte b = this.e;
            if (b == 0) {
                byte[] bArr = lopVar.a;
                int i = lopVar.b;
                int i2 = lopVar.c;
                while (true) {
                    if (i >= i2) {
                        lopVar.M(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.h && (b2 & 224) == 224;
                    this.h = z;
                    if (z2) {
                        lopVar.M(i + 1);
                        this.h = false;
                        lopVar2.a[1] = bArr[i];
                        this.f = 2;
                        this.e = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                ucl uclVar = (ucl) this.m;
                int iMin = Math.min(lopVar.a(), 4 - this.f);
                lopVar.k(lopVar2.a, this.f, iMin);
                int i3 = this.f + iMin;
                this.f = i3;
                if (i3 >= 4) {
                    lopVar2.M(0);
                    if (uclVar.a(lopVar2.m())) {
                        this.j = uclVar.c;
                        if (!this.g) {
                            this.i = (((long) uclVar.g) * 1000000) / ((long) uclVar.d);
                            nud nudVar = new nud();
                            nudVar.a = this.d;
                            nudVar.n = b4l.n(this.c);
                            nudVar.o = b4l.n(uclVar.b);
                            nudVar.p = 4096;
                            nudVar.I = uclVar.e;
                            nudVar.K = uclVar.d;
                            nudVar.d = this.a;
                            nudVar.f = this.b;
                            ((jbz) this.n).d(new a(nudVar));
                            this.g = true;
                        }
                        lopVar2.M(0);
                        ((jbz) this.n).g(4, lopVar2);
                        this.e = (byte) 2;
                    } else {
                        this.f = 0;
                        this.e = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    ea20.q();
                    return;
                }
                int iMin2 = Math.min(lopVar.a(), this.j - this.f);
                ((jbz) this.n).g(iMin2, lopVar);
                int i4 = this.f + iMin2;
                this.f = i4;
                if (i4 >= this.j) {
                    ln1.F(this.k != -9223372036854775807L);
                    ((jbz) this.n).a(this.k, 1, this.j, 0, null);
                    this.k += this.i;
                    this.f = 0;
                    this.e = (byte) 0;
                }
            }
        }
    }

    @Override // defpackage.zy30
    public void c() {
        this.e = (byte) 0;
        this.f = 0;
        this.h = false;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.zy30
    public void d(rd50 rd50Var) {
        ucl uclVar = (ucl) this.m;
        rd50 rd50Var2 = (rd50) this.l;
        i150.c((xs30) this.n);
        while (rd50Var.n() > 0) {
            byte b = this.e;
            if (b == 0) {
                byte[] bArr = rd50Var.a;
                int i = rd50Var.b;
                int i2 = rd50Var.c;
                while (true) {
                    if (i >= i2) {
                        rd50Var.j(i2);
                        break;
                    }
                    int i3 = i + 1;
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.h && (b2 & 224) == 224;
                    this.h = z;
                    if (z2) {
                        rd50Var.j(i3);
                        this.h = false;
                        rd50Var2.a[1] = bArr[i];
                        this.f = 2;
                        this.e = (byte) 1;
                        break;
                    }
                    i = i3;
                }
            } else if (b != 1) {
                int iMin = Math.min(rd50Var.n(), this.j - this.f);
                ((xs30) this.n).b(iMin, rd50Var);
                int i4 = this.f + iMin;
                this.f = i4;
                if (i4 >= this.j) {
                    i150.f(this.k != -9223372036854775807L);
                    ((xs30) this.n).c(this.k, 1, this.j, 0, null);
                    this.k += this.i;
                    this.f = 0;
                    this.e = (byte) 0;
                }
            } else {
                int iMin2 = Math.min(rd50Var.n(), 4 - this.f);
                rd50Var.f(rd50Var2.a, this.f, iMin2);
                int i5 = this.f + iMin2;
                this.f = i5;
                if (i5 >= 4) {
                    rd50Var2.j(0);
                    if (uclVar.b(rd50Var2.o())) {
                        this.j = uclVar.c;
                        if (!this.g) {
                            this.i = (((long) uclVar.g) * 1000000) / ((long) uclVar.d);
                            r570 r570Var = new r570();
                            r570Var.a = this.d;
                            r570Var.a(this.c);
                            r570Var.c(uclVar.b);
                            r570Var.m = 4096;
                            r570Var.B = uclVar.e;
                            r570Var.C = uclVar.d;
                            r570Var.d = this.a;
                            r570Var.f = this.b;
                            ((xs30) this.n).f(new r670(r570Var));
                            this.g = true;
                        }
                        rd50Var2.j(0);
                        ((xs30) this.n).b(4, rd50Var2);
                        this.e = (byte) 2;
                    } else {
                        this.f = 0;
                        this.e = (byte) 1;
                    }
                }
            }
        }
    }

    @Override // defpackage.f0a
    public void e() {
        this.e = (byte) 0;
        this.f = 0;
        this.h = false;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.d = a010Var.e;
        a010Var.b();
        this.n = e7cVar.I(a010Var.d, 1);
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.k = j;
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.d = a010Var.e;
        a010Var.d();
        this.n = es30Var.v(a010Var.d, 1);
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.k = j;
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
    }
}
