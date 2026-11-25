package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h0e {
    public final jbz a;
    public uez d;
    public hq8 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public a l;
    public a m;
    public boolean n;
    public final fbz b = new fbz((byte) 0);
    public final lop c = new lop();
    public final lop j = new lop(1);
    public final lop k = new lop();

    public h0e(jbz jbzVar, uez uezVar, hq8 hq8Var, a aVar) {
        this.a = jbzVar;
        this.d = uezVar;
        this.e = hq8Var;
        this.m = aVar;
        if (v5g.U(aVar.p)) {
            this.l = aVar;
        }
        this.d = uezVar;
        this.e = hq8Var;
        if (this.l == null) {
            jbzVar.d(this.m);
        }
        e();
    }

    public final int a() {
        int i;
        if (this.n) {
            i = this.b.i[this.f] ? 1 : 0;
        } else {
            i = this.d.g[this.f];
        }
        return b() != null ? 1073741824 | i : i;
    }

    public final ebz b() {
        if (this.n) {
            fbz fbzVar = this.b;
            hq8 hq8Var = (hq8) fbzVar.o;
            String str = va20.a;
            int i = hq8Var.a;
            ebz ebzVar = (ebz) fbzVar.p;
            if (ebzVar == null) {
                ebz[] ebzVarArr = this.d.a.n;
                ebzVar = ebzVarArr == null ? null : ebzVarArr[i];
            }
            if (ebzVar != null && ebzVar.a) {
                return ebzVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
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

    public final int d(int i, int i2) {
        lop lopVar;
        ebz ebzVarB = b();
        if (ebzVarB == null) {
            return 0;
        }
        int length = ebzVarB.d;
        fbz fbzVar = this.b;
        if (length != 0) {
            lopVar = (lop) fbzVar.q;
        } else {
            byte[] bArr = ebzVarB.e;
            String str = va20.a;
            int length2 = bArr.length;
            lop lopVar2 = this.k;
            lopVar2.K(length2, bArr);
            length = bArr.length;
            lopVar = lopVar2;
        }
        boolean z = fbzVar.j && fbzVar.k[this.f];
        boolean z2 = z || i2 != 0;
        lop lopVar3 = this.j;
        lopVar3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        lopVar3.M(0);
        jbz jbzVar = this.a;
        jbzVar.b(lopVar3, 1, 1);
        jbzVar.b(lopVar, length, 1);
        if (!z2) {
            return length + 1;
        }
        lop lopVar4 = this.c;
        if (!z) {
            lopVar4.J(8);
            byte[] bArr2 = lopVar4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            jbzVar.b(lopVar4, 8, 1);
            return length + 9;
        }
        lop lopVar5 = (lop) fbzVar.q;
        int iG = lopVar5.G();
        lopVar5.N(-2);
        int i3 = (iG * 6) + 2;
        if (i2 != 0) {
            lopVar4.J(i3);
            byte[] bArr3 = lopVar4.a;
            lopVar5.k(bArr3, 0, i3);
            int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i4 >> 8) & 255);
            bArr3[3] = (byte) (i4 & 255);
        } else {
            lopVar4 = lopVar5;
        }
        jbzVar.b(lopVar4, i3, 1);
        return length + 1 + i3;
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
        this.n = false;
    }
}
