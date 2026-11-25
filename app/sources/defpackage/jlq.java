package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jlq {
    public final long a;
    public final String b;
    public final lqq c;
    public final double d;
    public final boolean e;

    public jlq(long j, String str, lqq lqqVar, double d, boolean z) {
        str.getClass();
        lqqVar.getClass();
        this.a = j;
        this.b = str;
        this.c = lqqVar;
        this.d = d;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jlq)) {
            return false;
        }
        jlq jlqVar = (jlq) obj;
        return ulq.b(this.a, jlqVar.a) && Intrinsics.f(this.b, jlqVar.b) && this.c == jlqVar.c && n3l.g(this.d, jlqVar.d) && this.e == jlqVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.a(this.d, (this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31);
    }

    public final String toString() {
        String strC = ulq.c(this.a);
        String strK = n3l.k(this.d);
        StringBuilder sbW = rr4.w("PoiAlertPillViewState(poiId=", strC, ", poiName=", this.b, ", poiType=");
        sbW.append(this.c);
        sbW.append(", distanceTo=");
        sbW.append(strK);
        sbW.append(", isMetric=");
        return u.m(")", sbW, this.e);
    }
}
