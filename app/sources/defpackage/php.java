package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class php {
    public final long a;
    public final String b;
    public final es3 c;
    public final long d;

    public php(long j, String str, es3 es3Var, long j2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = es3Var;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof php)) {
            return false;
        }
        php phpVar = (php) obj;
        return q6p.b(this.a, phpVar.a) && Intrinsics.f(this.b, phpVar.b) && this.c.equals(phpVar.c) && this.d == phpVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + jg3.a(this.c.a, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParkParametersFromUI(id=", q6p.d(this.a), ", name=", this.b, ", estimatedDownloadSize=");
        sbW.append(this.c);
        sbW.append(", numberOfTrails=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
