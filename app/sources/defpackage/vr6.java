package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class vr6 {
    public static final ur6 Companion = new ur6();
    public final double a;
    public final double b;
    public final String c;
    public final String d;
    public final Long e;

    public /* synthetic */ vr6(int i, double d, double d2, String str, String str2, Long l) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, tr6.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = str;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr6)) {
            return false;
        }
        vr6 vr6Var = (vr6) obj;
        return Double.compare(this.a, vr6Var.a) == 0 && Double.compare(this.b, vr6Var.b) == 0 && Intrinsics.f(this.c, vr6Var.c) && Intrinsics.f(this.d, vr6Var.d) && Intrinsics.f(this.e, vr6Var.e);
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.e;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("CreateGroundReportRequest(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        sbT.append(", attributeUid=");
        sbT.append(this.c);
        sbT.append(", reportedAt=");
        sbT.append(this.d);
        sbT.append(", mapRemoteId=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }

    public vr6(String str, double d, double d2, String str2) {
        str.getClass();
        this.a = d;
        this.b = d2;
        this.c = str;
        this.d = str2;
        this.e = null;
    }
}
