package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yqf implements sy0, xa0 {
    public final Long a;
    public final ae0 b;
    public final String c;
    public final Boolean d;
    public final Boolean e;
    public final String f;
    public final Long g;

    public yqf(Long l, ae0 ae0Var, String str, Boolean bool, Boolean bool2, String str2, Long l2) {
        this.a = l;
        this.b = ae0Var;
        this.c = str;
        this.d = bool;
        this.e = bool2;
        this.f = str2;
        this.g = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "event id", linkedHashMapW);
        }
        linkedHashMapW.put("is deep linked from invite", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("owned by user", new gc0(this.e.booleanValue()));
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        Long l2 = this.g;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event details viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventDetailsViewed : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("entry_point", this.b), new Pair("event_id", this.c), new Pair("is_deep_linked_from_invite", this.d), new Pair("owned_by_user", this.e), new Pair("owner_id", this.f), new Pair("trail_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqf)) {
            return false;
        }
        yqf yqfVar = (yqf) obj;
        return Intrinsics.f(this.a, yqfVar.a) && this.b == yqfVar.b && Intrinsics.f(this.c, yqfVar.c) && this.d.equals(yqfVar.d) && this.e.equals(yqfVar.e) && Intrinsics.f(this.f, yqfVar.f) && Intrinsics.f(this.g, yqfVar.g);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ae0 ae0Var = this.b;
        int iHashCode2 = (iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        String str = this.c;
        int iC = cy3.c(this.e, cy3.c(this.d, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f;
        int iHashCode3 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.g;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HikeEventDetailsViewedEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", event_id=");
        sb.append(this.c);
        sb.append(", is_deep_linked_from_invite=");
        sb.append(this.d);
        sb.append(", owned_by_user=");
        phd.m(sb, this.e, ", owner_id=", this.f, ", trail_id=");
        return h18.m(sb, this.g, ")");
    }
}
