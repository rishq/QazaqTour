package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mkl {
    public final long a;
    public final String b;
    public final vie c;
    public final double d;
    public final String e;

    public mkl(long j, String str, vie vieVar, double d, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = vieVar;
        this.d = d;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkl)) {
            return false;
        }
        mkl mklVar = (mkl) obj;
        return s30.a(this.a, mklVar.a) && Intrinsics.f(this.b, mklVar.b) && this.c.equals(mklVar.c) && n3l.g(this.d, mklVar.d) && Intrinsics.f(this.e, mklVar.e);
    }

    public final int hashCode() {
        int iA = jg3.a(this.d, jwo.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31);
        String str = this.e;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strB = s30.b(this.a);
        String strK = n3l.k(this.d);
        StringBuilder sbW = rr4.w("NationalParkBound(parkId=", strB, ", parkName=", this.b, ", center=");
        sbW.append(this.c);
        sbW.append(", radius=");
        sbW.append(strK);
        sbW.append(", assetName=");
        return u.p(sbW, this.e, ")");
    }
}
