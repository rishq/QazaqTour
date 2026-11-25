package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nzf implements qzf {
    public final long a;
    public final String b;
    public final double c;
    public final lqq d;

    public nzf(double d, long j, lqq lqqVar, String str) {
        str.getClass();
        lqqVar.getClass();
        this.a = j;
        this.b = str;
        this.c = d;
        this.d = lqqVar;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final lqq c() {
        return this.d;
    }

    public final double d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nzf)) {
            return false;
        }
        nzf nzfVar = (nzf) obj;
        return this.a == nzfVar.a && Intrinsics.f(this.b, nzfVar.b) && Double.compare(this.c, nzfVar.c) == 0 && this.d == nzfVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PoiSelected(poiId=", ", name=", this.b);
        jg3.o(sbS, ", popularity=", this.c, ", poiType=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
