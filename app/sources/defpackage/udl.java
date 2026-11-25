package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class udl {
    public final long a;
    public final long b;
    public final String c;
    public final double d;
    public final tdl e;
    public final double f;

    public udl(long j, long j2, String str, double d, tdl tdlVar, double d2) {
        str.getClass();
        tdlVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = d;
        this.e = tdlVar;
        this.f = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof udl)) {
            return false;
        }
        udl udlVar = (udl) obj;
        return v30.b(this.a, udlVar.a) && r30.b(this.b, udlVar.b) && Intrinsics.f(this.c, udlVar.c) && Double.compare(this.d, udlVar.d) == 0 && this.e == udlVar.e && n3l.g(this.f, udlVar.f);
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + ((this.e.hashCode() + jg3.a(this.d, fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31)) * 31);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        String strC = r30.c(this.b);
        String strK = n3l.k(this.f);
        StringBuilder sbW = rr4.w("MultiDaySegment(trailId=", strD, ", mapId=", strC, ", title=");
        sbW.append(this.c);
        sbW.append(", rating=");
        sbW.append(this.d);
        sbW.append(", difficulty=");
        sbW.append(this.e);
        sbW.append(", length=");
        sbW.append(strK);
        sbW.append(")");
        return sbW.toString();
    }
}
