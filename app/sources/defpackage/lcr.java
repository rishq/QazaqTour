package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lcr {
    public final String a;
    public final long b;
    public final int c;
    public final String d;

    public lcr(long j, String str, String str2, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lcr)) {
            return false;
        }
        lcr lcrVar = (lcr) obj;
        return this.a.equals(lcrVar.a) && this.b == lcrVar.b && this.c == lcrVar.c && Intrinsics.f(this.d, lcrVar.d);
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
