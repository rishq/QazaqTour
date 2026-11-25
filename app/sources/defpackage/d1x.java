package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d1x {
    public final long a;
    public final String b;
    public final n6p c;

    public d1x(long j, String str, n6p n6pVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = n6pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1x)) {
            return false;
        }
        d1x d1xVar = (d1x) obj;
        return s30.a(this.a, d1xVar.a) && Intrinsics.f(this.b, d1xVar.b) && this.c.equals(d1xVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("StampShareItem(parkId=", s30.b(this.a), ", parkName=", this.b, ", assetIdentifier=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
