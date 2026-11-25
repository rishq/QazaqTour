package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d16 {
    public final int a;
    public final String b;
    public final long c;
    public final String d;
    public final boolean e;

    public d16(String str, String str2, boolean z, int i, long j) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d16)) {
            return false;
        }
        d16 d16Var = (d16) obj;
        return this.a == d16Var.a && Intrinsics.f(this.b, d16Var.b) && this.c == d16Var.c && Intrinsics.f(this.d, d16Var.d) && this.e == d16Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fbu.a(u.b(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "ConnectionIntegrationItemModel(thumbnailId=", ", name=", this.b, ", id=");
        jg3.j(this.c, ", buttonText=", this.d, sbM);
        return coi.m(sbM, ", showShimmer=", this.e, ")");
    }
}
