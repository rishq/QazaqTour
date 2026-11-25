package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ue implements sy0, xa0 {
    public final String a;
    public final boolean b;
    public final String c;
    public final wd0 d;

    public ue(String str, boolean z, String str2, wd0 wd0Var) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activities count", linkedHashMapW);
        }
        linkedHashMapW.put("owned by user", new gc0(this.b));
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        wd0 wd0Var = this.d;
        if (wd0Var != null) {
            linkedHashMapW.put("tab location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("activities viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivitiesViewed : ", sjk.e(new Pair("activities_count", this.a), new Pair("owned_by_user", Boolean.valueOf(this.b)), new Pair("owner_id", this.c), new Pair("tab_location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue)) {
            return false;
        }
        ue ueVar = (ue) obj;
        return Intrinsics.f(this.a, ueVar.a) && this.b == ueVar.b && Intrinsics.f(this.c, ueVar.c) && this.d == ueVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iB = jg3.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        wd0 wd0Var = this.d;
        return iHashCode + (wd0Var != null ? wd0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "ActivitiesViewedEvent(activities_count=", this.a, ", owned_by_user=", ", owner_id=");
        sbR.append(this.c);
        sbR.append(", tab_location=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
