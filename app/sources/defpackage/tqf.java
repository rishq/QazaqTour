package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tqf implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final Long e;

    public tqf(Long l, String str, Boolean bool, String str2, Long l2) {
        this.a = l;
        this.b = str;
        this.c = bool;
        this.d = str2;
        this.e = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "event id", linkedHashMapW);
        }
        linkedHashMapW.put("owned by user", new gc0(this.c.booleanValue()));
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event add people clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventAddPeopleClicked : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("event_id", this.b), new Pair("owned_by_user", this.c), new Pair("owner_id", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tqf)) {
            return false;
        }
        tqf tqfVar = (tqf) obj;
        return Intrinsics.f(this.a, tqfVar.a) && Intrinsics.f(this.b, tqfVar.b) && this.c.equals(tqfVar.c) && Intrinsics.f(this.d, tqfVar.d) && Intrinsics.f(this.e, tqfVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iC = cy3.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("HikeEventAddPeopleClickedEvent(custom_route_id=", this.a, ", event_id=", this.b, ", owned_by_user=");
        phd.m(sbG, this.c, ", owner_id=", this.d, ", trail_id=");
        return h18.m(sbG, this.e, ")");
    }
}
