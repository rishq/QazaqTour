package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wqf implements sy0, xa0 {
    public final Long a;
    public final ae0 b;
    public final String c;
    public final Boolean d;
    public final Long e;

    public wqf(Long l, ae0 ae0Var, String str, Boolean bool, Long l2) {
        this.a = l;
        this.b = ae0Var;
        this.c = str;
        this.d = bool;
        this.e = l2;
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
        linkedHashMapW.put("has note", new gc0(this.d.booleanValue()));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event created", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventCreated : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("entry_point", this.b), new Pair("event_id", this.c), new Pair("has_note", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wqf)) {
            return false;
        }
        wqf wqfVar = (wqf) obj;
        return Intrinsics.f(this.a, wqfVar.a) && this.b == wqfVar.b && Intrinsics.f(this.c, wqfVar.c) && this.d.equals(wqfVar.d) && Intrinsics.f(this.e, wqfVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ae0 ae0Var = this.b;
        int iHashCode2 = (iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        String str = this.c;
        int iC = cy3.c(this.d, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        Long l2 = this.e;
        return iC + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HikeEventCreatedEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", event_id=");
        sb.append(this.c);
        sb.append(", has_note=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
