package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ba4 implements sy0, xa0 {
    public final long a;
    public final ae0 b;
    public final ol0 c;
    public final Long d;
    public final String e;

    public ba4(long j, ae0 ae0Var, ol0 ol0Var, Long l, String str) {
        ae0Var.getClass();
        ol0Var.getClass();
        this.a = j;
        this.b = ae0Var;
        this.c = ol0Var;
        this.d = l;
        this.e = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("card id", new jz0(this.a));
        linkedHashMapW.put("card location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("card type", new sz0(this.c.getAnalyticsValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        String str = this.e;
        if (str != null) {
            u.C(str, "park id", linkedHashMapW);
        }
        gb0Var.b("card download clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CardDownloadClicked : ", sjk.e(new Pair("card_id", Long.valueOf(this.a)), new Pair("card_location", this.b), new Pair("card_type", this.c), new Pair("custom_route_id", this.d), new Pair(mcp.ParkIdAttributeKey, this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba4)) {
            return false;
        }
        ba4 ba4Var = (ba4) obj;
        return this.a == ba4Var.a && this.b == ba4Var.b && this.c == ba4Var.c && Intrinsics.f(this.d, ba4Var.d) && Intrinsics.f(this.e, ba4Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardDownloadClickedEvent(card_id=");
        sb.append(this.a);
        sb.append(", card_location=");
        sb.append(this.b);
        sb.append(", card_type=");
        sb.append(this.c);
        sb.append(", custom_route_id=");
        sb.append(this.d);
        return u.q(sb, ", park_id=", this.e, ")");
    }

    public /* synthetic */ ba4(long j, ae0 ae0Var, ol0 ol0Var, Long l, String str, int i) {
        this(j, ae0Var, ol0Var, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str);
    }
}
