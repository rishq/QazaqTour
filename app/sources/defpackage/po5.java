package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class po5 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final Long d;
    public final Long e;

    public po5(boolean z, boolean z2, boolean z3, Long l, Long l2) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = l;
        this.e = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po5)) {
            return false;
        }
        po5 po5Var = (po5) obj;
        return this.a == po5Var.a && this.b == po5Var.b && this.c == po5Var.c && Intrinsics.f(this.d, po5Var.d) && Intrinsics.f(this.e, po5Var.e);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Long l = this.d;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("ConditionReportNavigatorContext(isOnline=", this.a, ", isRecording=", this.b, ", isRouteLoaded=");
        sbE.append(this.c);
        sbE.append(", mapRemoteId=");
        sbE.append(this.d);
        sbE.append(", trailRemoteId=");
        return h18.m(sbE, this.e, ")");
    }
}
