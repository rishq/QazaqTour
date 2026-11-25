package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xd {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public xd(long j, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd)) {
            return false;
        }
        xd xdVar = (xd) obj;
        return Intrinsics.f(this.a, xdVar.a) && Intrinsics.f(this.b, xdVar.b) && Intrinsics.f(this.c, xdVar.c) && this.d == xdVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Long.hashCode(this.d) + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ActiveSpan(spanId=", this.a, ", parentSpanId=", this.b, ", name=");
        sh5.t(this.d, this.c, ", startTimeMs=", sbW);
        sbW.append(")");
        return sbW.toString();
    }
}
