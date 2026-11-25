package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h9f implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final String c;
    public final ej0 d;
    public final Long e;

    public h9f(String str, Long l, String str2, ej0 ej0Var, Long l2, int i) {
        str2 = (i & 4) != 0 ? null : str2;
        l2 = (i & 32) != 0 ? null : l2;
        str.getClass();
        ej0Var.getClass();
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = ej0Var;
        this.e = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("guide id", new sz0(this.a));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("horizontal index", new jz0(l.longValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "park id", linkedHashMapW);
        }
        linkedHashMapW.put("source type", new sz0(this.d.getAnalyticsValue()));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("vertical index", new jz0(l2.longValue()));
        }
        gb0Var.b("guide clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideClicked : ", sjk.e(new Pair("guide_id", this.a), new Pair("horizontal_index", this.b), new Pair(mcp.ParkIdAttributeKey, this.c), new Pair("source_id", null), new Pair("source_type", this.d), new Pair("vertical_index", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9f)) {
            return false;
        }
        h9f h9fVar = (h9f) obj;
        return Intrinsics.f(this.a, h9fVar.a) && Intrinsics.f(this.b, h9fVar.b) && Intrinsics.f(this.c, h9fVar.c) && this.d == h9fVar.d && Intrinsics.f(this.e, h9fVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 961)) * 31;
        Long l2 = this.e;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("GuideClickedEvent(guide_id=", this.a, ", horizontal_index=", this.b, ", park_id=");
        sbH.append(this.c);
        sbH.append(", source_id=null, source_type=");
        sbH.append(this.d);
        sbH.append(", vertical_index=");
        return h18.m(sbH, this.e, ")");
    }
}
