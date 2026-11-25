package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h1n extends hsi {
    public final long b;
    public final String c;
    public final rpt d;

    public h1n(long j, String str, rpt rptVar) {
        super(new sit(zi3.B(str), qri.T(rptVar), j));
        this.b = j;
        this.c = str;
        this.d = rptVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1n)) {
            return false;
        }
        h1n h1nVar = (h1n) obj;
        return this.b == h1nVar.b && Intrinsics.f(this.c, h1nVar.c) && Intrinsics.f(this.d, h1nVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        rpt rptVar = this.d;
        return iHashCode2 + (rptVar != null ? rptVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "ReviewFlowExitedSaveTapped(trailId=", ", activityUid=", this.c);
        sbS.append(", currentStep=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
