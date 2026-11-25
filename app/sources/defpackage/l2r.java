package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l2r implements n2r {
    public final boolean a;
    public final um b;

    public l2r(boolean z, um umVar) {
        umVar.getClass();
        this.a = z;
        this.b = umVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2r)) {
            return false;
        }
        l2r l2rVar = (l2r) obj;
        return this.a == l2rVar.a && Intrinsics.f(this.b, l2rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PlanYourVisit(showsPopularTimes=" + this.a + ", activityTags=" + this.b + ")";
    }
}
