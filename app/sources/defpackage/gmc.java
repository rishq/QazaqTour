package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gmc {
    public final String a;
    public final yto b;

    public gmc(String str, yto ytoVar) {
        str.getClass();
        this.a = str;
        this.b = ytoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gmc)) {
            return false;
        }
        gmc gmcVar = (gmc) obj;
        return Intrinsics.f(this.a, gmcVar.a) && this.b.equals(gmcVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FeedPagingKey(cursoredUrl=" + this.a + ", pageIndexCountBoundary=" + this.b + ")";
    }
}
