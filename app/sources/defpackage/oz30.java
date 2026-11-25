package defpackage;

import io.ktor.util.cio.ByteBufferPoolKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oz30 implements tz30 {
    public final nz30 a;
    public final rd50 b = new rd50(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public oz30(nz30 nz30Var) {
        this.a = nz30Var;
    }

    @Override // defpackage.tz30
    public final void a(int i, rd50 rd50Var) {
        int iT;
        int i2 = i & 1;
        if (i2 != 0) {
            iT = rd50Var.b + rd50Var.t();
        } else {
            iT = -1;
        }
        if (this.f) {
            if (i2 == 0) {
                return;
            }
            this.f = false;
            rd50Var.j(iT);
            this.d = 0;
        }
        while (rd50Var.n() > 0) {
            int i3 = this.d;
            rd50 rd50Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iT2 = rd50Var.t();
                    rd50Var.j(rd50Var.b - 1);
                    if (iT2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(rd50Var.n(), 3 - this.d);
                rd50Var.f(rd50Var2.a, this.d, iMin);
                int i4 = this.d + iMin;
                this.d = i4;
                if (i4 == 3) {
                    rd50Var2.j(0);
                    rd50Var2.i(3);
                    rd50Var2.k(1);
                    int iT3 = rd50Var2.t();
                    boolean z = (iT3 & 128) != 0;
                    int iT4 = rd50Var2.t();
                    this.e = z;
                    int i5 = (((iT3 & 15) << 8) | iT4) + 3;
                    this.c = i5;
                    byte[] bArr = rd50Var2.a;
                    if (bArr.length < i5) {
                        int length = bArr.length;
                        rd50Var2.e(Math.min(ByteBufferPoolKt.DEFAULT_BUFFER_SIZE, Math.max(i5, length + length)));
                    }
                }
            } else {
                int iMin2 = Math.min(rd50Var.n(), this.c - i3);
                rd50Var.f(rd50Var2.a, this.d, iMin2);
                int i6 = this.d + iMin2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.e) {
                        rd50Var2.i(i7);
                    } else {
                        if (vi50.l(0, i7, -1, rd50Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        rd50Var2.i(this.c - 4);
                    }
                    rd50Var2.j(0);
                    this.a.d(rd50Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.tz30
    public final void e(uh50 uh50Var, es30 es30Var, a010 a010Var) {
        this.a.e(uh50Var, es30Var, a010Var);
        this.f = true;
    }

    @Override // defpackage.tz30
    public final void i() {
        this.f = true;
    }
}
