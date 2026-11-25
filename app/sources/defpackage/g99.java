package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g99 implements h99 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public g99(int i, String str, String str2, String str3, boolean z) {
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        z = (i & 8) != 0 ? false : z;
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g99)) {
            return false;
        }
        g99 g99Var = (g99) obj;
        return Intrinsics.f(this.a, g99Var.a) && Intrinsics.f(this.b, g99Var.b) && Intrinsics.f(this.c, g99Var.c) && this.d == g99Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(staticMapUrl=", this.a, ", diskCacheKey=", this.b, ", memoryCacheKey=");
        sbW.append(this.c);
        sbW.append(", isUpdatedFromRefresh=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
