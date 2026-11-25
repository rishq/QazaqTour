package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dsg implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final String c;

    public dsg(Long l, String str, String str2) {
        this.a = l;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("dwell time seconds", new jz0(this.a.longValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        linkedHashMapW.put("page slug", new sz0(this.c));
        gb0Var.b("inspirational list page viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListPageViewed : ", sjk.e(new Pair("dwell_time_seconds", this.a), new Pair("inspirational_list_type", this.b), new Pair("page_slug", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dsg)) {
            return false;
        }
        dsg dsgVar = (dsg) obj;
        return this.a.equals(dsgVar.a) && Intrinsics.f(this.b, dsgVar.b) && this.c.equals(dsgVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return u.p(hza.g("InspirationalListPageViewedEvent(dwell_time_seconds=", this.a, ", inspirational_list_type=", this.b, ", page_slug="), this.c, ")");
    }
}
