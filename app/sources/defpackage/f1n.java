package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f1n extends hsi {
    public final long b;
    public final String c;
    public final int d;
    public final rpt e;

    public f1n(long j, String str, int i, rpt rptVar) {
        super(new rit(null, zi3.B(str), qri.T(rptVar), j));
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = rptVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1n)) {
            return false;
        }
        f1n f1nVar = (f1n) obj;
        return this.b == f1nVar.b && Intrinsics.f(this.c, f1nVar.c) && this.d == f1nVar.d && Intrinsics.f(this.e, f1nVar.e);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        String str = this.c;
        int iA = d6e.a(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        rpt rptVar = this.e;
        return (iA + (rptVar != null ? rptVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "ReviewFlowExited(trailId=", ", activityUid=", this.c);
        sbS.append(", screenIndex=");
        sbS.append(this.d);
        sbS.append(", currentStep=");
        sbS.append(this.e);
        sbS.append(", abandonedField=null)");
        return sbS.toString();
    }
}
