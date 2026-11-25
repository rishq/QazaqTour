package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o1n extends hsi {
    public final Long b;
    public final String c;

    public o1n(Long l, String str) {
        super(new hot(zi3.B(str), l));
        this.b = l;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1n)) {
            return false;
        }
        o1n o1nVar = (o1n) obj;
        return Intrinsics.f(this.b, o1nVar.b) && Intrinsics.f(this.c, o1nVar.c);
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewReportIssueTapped(trailId=" + this.b + ", activityUid=" + this.c + ")";
    }
}
