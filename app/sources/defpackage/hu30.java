package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hu30 implements s340 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public hu30(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static hu30 b(rd50 rd50Var) {
        int iO = rd50Var.o();
        String strE = x540.e(rd50Var.b(rd50Var.o(), StandardCharsets.US_ASCII));
        String strB = rd50Var.b(rd50Var.o(), StandardCharsets.UTF_8);
        int iO2 = rd50Var.o();
        int iO3 = rd50Var.o();
        int iO4 = rd50Var.o();
        int iO5 = rd50Var.o();
        int iO6 = rd50Var.o();
        byte[] bArr = new byte[iO6];
        rd50Var.f(bArr, 0, iO6);
        return new hu30(iO, strE, strB, iO2, iO3, iO4, iO5, bArr);
    }

    @Override // defpackage.s340
    public final void a(p18 p18Var) {
        p18Var.a(this.a, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hu30.class != obj.getClass()) {
            return false;
        }
        hu30 hu30Var = (hu30) obj;
        return this.a == hu30Var.a && this.b.equals(hu30Var.b) && this.c.equals(hu30Var.c) && this.d == hu30Var.d && this.e == hu30Var.e && this.f == hu30Var.f && this.g == hu30Var.g && Arrays.equals(this.h, hu30Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((((this.c.hashCode() + ((this.b.hashCode() + ((this.a + 527) * 31)) * 31)) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
