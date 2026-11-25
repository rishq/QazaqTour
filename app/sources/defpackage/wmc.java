package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wmc implements xmc {
    public final ae3 a;
    public final String b;

    public wmc(ae3 ae3Var, String str) {
        ae3Var.getClass();
        str.getClass();
        this.a = ae3Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wmc)) {
            return false;
        }
        wmc wmcVar = (wmc) obj;
        return Intrinsics.f(this.a, wmcVar.a) && Intrinsics.f(this.b, wmcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(commentSummary=" + this.a + ", deleteCommentUrl=" + this.b + ")";
    }
}
