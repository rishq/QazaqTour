package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class srz implements etz {
    public final String a;
    public final String b;
    public final qc00 c;

    public srz(String str, String str2, qc00 qc00Var) {
        str.getClass();
        str2.getClass();
        qc00Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = qc00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof srz)) {
            return false;
        }
        srz srzVar = (srz) obj;
        return Intrinsics.f(this.a, srzVar.a) && Intrinsics.f(this.b, srzVar.b) && this.c == srzVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PreviewTrail(trailName=", this.a, ", location=", this.b, ", ctaText=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
