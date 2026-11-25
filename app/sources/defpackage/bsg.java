package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bsg implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final String c;
    public final Long d;
    public final sj0 e;

    public bsg(Long l, String str, String str2, Long l2, sj0 sj0Var) {
        sj0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = l2;
        this.e = sj0Var;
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
        linkedHashMapW.put("section index", new jz0(this.d.longValue()));
        linkedHashMapW.put("section type", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("inspirational list page section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListPageSectionViewed : ", sjk.e(new Pair("dwell_time_seconds", this.a), new Pair("inspirational_list_type", this.b), new Pair("page_slug", this.c), new Pair("section_index", this.d), new Pair("section_type", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bsg)) {
            return false;
        }
        bsg bsgVar = (bsg) obj;
        return this.a.equals(bsgVar.a) && Intrinsics.f(this.b, bsgVar.b) && this.c.equals(bsgVar.c) && this.d.equals(bsgVar.d) && this.e == bsgVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.e.hashCode() + coi.e(this.d, fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("InspirationalListPageSectionViewedEvent(dwell_time_seconds=", this.a, ", inspirational_list_type=", this.b, ", page_slug=");
        sbG.append(this.c);
        sbG.append(", section_index=");
        sbG.append(this.d);
        sbG.append(", section_type=");
        sbG.append(this.e);
        sbG.append(")");
        return sbG.toString();
    }
}
