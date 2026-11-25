package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vz00 {
    public final byte[] a;
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public vz00(byte b) {
        switch (b) {
            case 1:
                this.a = new byte[10];
                break;
            default:
                this.a = new byte[10];
                break;
        }
    }

    public void a(jbz jbzVar, ibz ibzVar) {
        if (this.c > 0) {
            jbzVar.a(this.d, this.e, this.f, this.g, ibzVar);
            this.c = 0;
        }
    }

    public void b(jbz jbzVar, long j, int i, int i2, int i3, ibz ibzVar) {
        ln1.E("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(jbzVar, ibzVar);
            }
        }
    }

    public void c(d7c d7cVar) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i = 0;
        d7cVar.J(bArr, 0, 10);
        d7cVar.l();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }

    public void d(xs30 xs30Var, ws30 ws30Var) {
        if (this.c > 0) {
            xs30Var.c(this.d, this.e, this.f, this.g, ws30Var);
            this.c = 0;
        }
    }

    public void e(xs30 xs30Var, long j, int i, int i2, int i3, ws30 ws30Var) {
        if (!(this.g <= i2 + i3)) {
            k530.f("TrueHD chunk samples must be contiguous in the sample queue.");
            return;
        }
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                d(xs30Var, ws30Var);
            }
        }
    }

    public void f(ds30 ds30Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        ds30Var.F(bArr, 0, 10);
        ds30Var.j();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.b = true;
        }
    }
}
