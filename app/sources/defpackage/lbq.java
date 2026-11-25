package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbq {
    public final long a;
    public final long b;
    public final String c;
    public final long d;

    public lbq(long j, long j2, long j3, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbq)) {
            return false;
        }
        lbq lbqVar = (lbq) obj;
        return this.a == lbqVar.a && this.b == lbqVar.b && Intrinsics.f(this.c, lbqVar.c) && this.d == lbqVar.d;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Long.hashCode(this.d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "PhotoUiModel(localId=", ", remoteId=");
        jg3.j(this.b, ", localPath=", this.c, sbP);
        return hza.c(this.d, ", userRemoteId=", ")", sbP);
    }
}
