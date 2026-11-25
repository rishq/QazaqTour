package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wqa {
    public final long a;
    public final String b;
    public final double c;
    public final double d;
    public final double e;
    public final String f;

    public wqa(long j, String str, double d, double d2, double d3, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wqa)) {
            return false;
        }
        wqa wqaVar = (wqa) obj;
        return this.a == wqaVar.a && Intrinsics.f(this.b, wqaVar.b) && Double.compare(this.c, wqaVar.c) == 0 && Double.compare(this.d, wqaVar.d) == 0 && Double.compare(this.e, wqaVar.e) == 0 && Intrinsics.f(this.f, wqaVar.f);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31);
        String str = this.f;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityParkBounds(parkCanonicalId=", ", name=", this.b);
        jg3.o(sbS, ", latitude=", this.c, ", longitude=");
        sbS.append(this.d);
        jg3.o(sbS, ", radius=", this.e, ", assetName=");
        return u.p(sbS, this.f, ")");
    }
}
