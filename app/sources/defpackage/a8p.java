package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a8p implements sy0, xa0 {
    public final Long a;
    public final ij0 b;
    public final String c;
    public final String d;

    public a8p(Long l, ij0 ij0Var, String str, String str2) {
        ij0Var.getClass();
        str.getClass();
        this.a = l;
        this.b = ij0Var;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("horizontal index", new jz0(this.a.longValue()));
        linkedHashMapW.put("location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("park id", new sz0(this.c));
        String str = this.d;
        if (str != null) {
            u.C(str, "sight id", linkedHashMapW);
        }
        gb0Var.b("park details highlight tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDetailsHighlightTapped : ", sjk.e(new Pair("horizontal_index", this.a), new Pair("location", this.b), new Pair(mcp.ParkIdAttributeKey, this.c), new Pair("sight_id", this.d), new Pair("vertical_index", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8p)) {
            return false;
        }
        a8p a8pVar = (a8p) obj;
        return this.a.equals(a8pVar.a) && this.b == a8pVar.b && Intrinsics.f(this.c, a8pVar.c) && Intrinsics.f(this.d, a8pVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        return (iA + (str == null ? 0 : str.hashCode())) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParkDetailsHighlightTappedEvent(horizontal_index=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", park_id=");
        return rr4.r(sb, this.c, ", sight_id=", this.d, ", vertical_index=null)");
    }
}
