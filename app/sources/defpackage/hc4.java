package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hc4 implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final Long c;

    public hc4(int i, Long l, Long l2, String str) {
        str = (i & 1) != 0 ? null : str;
        l = (i & 2) != 0 ? null : l;
        l2 = (i & 4) != 0 ? null : l2;
        this.a = str;
        this.b = l;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "list id", linkedHashMapW);
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("cell coverage callout tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CellCoverageCalloutTapped : ", sjk.e(new Pair("list_id", this.a), new Pair(mcp.ParkIdAttributeKey, this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc4)) {
            return false;
        }
        hc4 hc4Var = (hc4) obj;
        return Intrinsics.f(this.a, hc4Var.a) && Intrinsics.f(this.b, hc4Var.b) && Intrinsics.f(this.c, hc4Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return h18.m(hza.h("CellCoverageCalloutTappedEvent(list_id=", this.a, ", park_id=", this.b, ", trail_id="), this.c, ")");
    }
}
