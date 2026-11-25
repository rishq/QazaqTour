package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w45 implements x45 {
    public final String a;
    public final long b;
    public final int c;
    public final String d;

    public w45(long j, String str, String str2, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w45)) {
            return false;
        }
        w45 w45Var = (w45) obj;
        return this.a.equals(w45Var.a) && this.b == w45Var.b && this.c == w45Var.c && Intrinsics.f(this.d, w45Var.d);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c, u.b(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "UpdateMapReview(feedPostRemoteId=", vzs.a(this.a), ", mapRemoteId=");
        sbT.append(", starRating=");
        sbT.append(this.c);
        sbT.append(", comment=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
