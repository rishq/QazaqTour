package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class brf implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final mj0 c;
    public final Long d;

    public brf(Long l, String str, mj0 mj0Var, Long l2) {
        this.a = l;
        this.b = str;
        this.c = mj0Var;
        this.d = l2;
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
        mj0 mj0Var = this.c;
        if (mj0Var != null) {
            linkedHashMapW.put("rsvp state", new sz0(mj0Var.getAnalyticsValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event rsvp clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventRSVPClicked : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("event_id", this.b), new Pair("rsvp_state", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof brf)) {
            return false;
        }
        brf brfVar = (brf) obj;
        return Intrinsics.f(this.a, brfVar.a) && Intrinsics.f(this.b, brfVar.b) && this.c == brfVar.c && Intrinsics.f(this.d, brfVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        mj0 mj0Var = this.c;
        int iHashCode3 = (iHashCode2 + (mj0Var == null ? 0 : mj0Var.hashCode())) * 31;
        Long l2 = this.d;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("HikeEventRSVPClickedEvent(custom_route_id=", this.a, ", event_id=", this.b, ", rsvp_state=");
        sbG.append(this.c);
        sbG.append(", trail_id=");
        sbG.append(this.d);
        sbG.append(")");
        return sbG.toString();
    }
}
