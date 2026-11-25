package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class meq {
    public final String a;
    public final String b;
    public final qeq c;

    public meq(String str, String str2, qeq qeqVar) {
        qeqVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = qeqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof meq)) {
            return false;
        }
        meq meqVar = (meq) obj;
        return this.a.equals(meqVar.a) && Intrinsics.f(this.b, meqVar.b) && this.c == meqVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PlanYourVisitLinkListItemViewState(title=", this.a, ", description=", this.b, ", type=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
