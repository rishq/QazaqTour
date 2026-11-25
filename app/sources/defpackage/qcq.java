package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qcq implements e2l {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public qcq(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static qcq d(lop lopVar) {
        int iM = lopVar.m();
        String strN = b4l.n(lopVar.x(lopVar.m(), StandardCharsets.US_ASCII));
        String strX = lopVar.x(lopVar.m(), StandardCharsets.UTF_8);
        int iM2 = lopVar.m();
        int iM3 = lopVar.m();
        int iM4 = lopVar.m();
        int iM5 = lopVar.m();
        int iM6 = lopVar.m();
        byte[] bArr = new byte[iM6];
        lopVar.k(bArr, 0, iM6);
        return new qcq(iM, strN, strX, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // defpackage.e2l
    public final void b(s18 s18Var) {
        s18Var.a(this.a, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qcq.class != obj.getClass()) {
            return false;
        }
        qcq qcqVar = (qcq) obj;
        return this.a == qcqVar.a && this.b.equals(qcqVar.b) && this.c.equals(qcqVar.c) && this.d == qcqVar.d && this.e == qcqVar.e && this.f == qcqVar.f && this.g == qcqVar.g && Arrays.equals(this.h, qcqVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((fbu.a(fbu.a((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
