package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gw30 {
    public final xs30 a;
    public vw30 d;
    public dw30 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final String j;
    public boolean m;
    public final fbz b = new fbz((byte) 1);
    public final rd50 c = new rd50();
    public final rd50 k = new rd50(1);
    public final rd50 l = new rd50();

    public gw30(xs30 xs30Var, vw30 vw30Var, dw30 dw30Var, String str) {
        this.a = xs30Var;
        this.d = vw30Var;
        this.e = dw30Var;
        this.j = str;
        d(vw30Var, dw30Var);
    }

    public final int a() {
        int i;
        if (this.m) {
            i = this.b.i[this.f] ? 1 : 0;
        } else {
            i = this.d.g[this.f];
        }
        return c() != null ? 1073741824 | i : i;
    }

    public final int b(int i, int i2) {
        rd50 rd50Var;
        uw30 uw30VarC = c();
        if (uw30VarC == null) {
            return 0;
        }
        int length = uw30VarC.d;
        fbz fbzVar = this.b;
        if (length != 0) {
            rd50Var = (rd50) fbzVar.q;
        } else {
            byte[] bArr = uw30VarC.e;
            int i3 = vi50.a;
            length = bArr.length;
            rd50 rd50Var2 = this.l;
            rd50Var2.h(length, bArr);
            rd50Var = rd50Var2;
        }
        boolean z = fbzVar.j && fbzVar.k[this.f];
        boolean z2 = z || i2 != 0;
        int i4 = true != z2 ? 0 : 128;
        rd50 rd50Var3 = this.k;
        rd50Var3.a[0] = (byte) (i4 | length);
        rd50Var3.j(0);
        xs30 xs30Var = this.a;
        xs30Var.a(rd50Var3, 1, 1);
        xs30Var.a(rd50Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        rd50 rd50Var4 = this.c;
        if (!z) {
            rd50Var4.g(8);
            byte[] bArr2 = rd50Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) i2;
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            xs30Var.a(rd50Var4, 8, 1);
            return length + 9;
        }
        int i5 = length + 1;
        rd50 rd50Var5 = (rd50) fbzVar.q;
        int iX = rd50Var5.x();
        rd50Var5.k(-2);
        int i6 = (iX * 6) + 2;
        if (i2 != 0) {
            rd50Var4.g(i6);
            byte[] bArr3 = rd50Var4.a;
            rd50Var5.f(bArr3, 0, i6);
            int i7 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i7 >> 8) & 255);
            bArr3[3] = (byte) (i7 & 255);
        } else {
            rd50Var4 = rd50Var5;
        }
        xs30Var.a(rd50Var4, i6, 1);
        return i5 + i6;
    }

    public final uw30 c() {
        if (!this.m) {
            return null;
        }
        fbz fbzVar = this.b;
        dw30 dw30Var = (dw30) fbzVar.o;
        int i = vi50.a;
        int i2 = dw30Var.a;
        uw30 uw30Var = (uw30) fbzVar.p;
        if (uw30Var == null) {
            uw30Var = this.d.a.l[i2];
        }
        if (uw30Var == null || !uw30Var.a) {
            return null;
        }
        return uw30Var;
    }

    public final void d(vw30 vw30Var, dw30 dw30Var) {
        this.d = vw30Var;
        this.e = dw30Var;
        r670 r670Var = vw30Var.a.g;
        r670Var.getClass();
        r570 r570Var = new r570(r670Var);
        r570Var.a(this.j);
        this.a.f(new r670(r570Var));
        e();
    }

    public final void e() {
        fbz fbzVar = this.b;
        fbzVar.c = 0;
        fbzVar.m = 0L;
        fbzVar.n = false;
        fbzVar.j = false;
        fbzVar.l = false;
        fbzVar.p = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.m = false;
    }

    public final boolean f() {
        this.f++;
        if (!this.m) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.f;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }
}
