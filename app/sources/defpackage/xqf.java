package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xqf implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final Long c;

    public xqf(Long l, Long l2, String str) {
        this.a = l;
        this.b = str;
        this.c = l2;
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
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event deleted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventDeleted : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("event_id", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqf)) {
            return false;
        }
        xqf xqfVar = (xqf) obj;
        return Intrinsics.f(this.a, xqfVar.a) && Intrinsics.f(this.b, xqfVar.b) && Intrinsics.f(this.c, xqfVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return h18.m(hza.g("HikeEventDeletedEvent(custom_route_id=", this.a, ", event_id=", this.b, ", trail_id="), this.c, ")");
    }
}
