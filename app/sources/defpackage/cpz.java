package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cpz implements sy0, xa0 {
    public final ew0 a;
    public final ew0 b;
    public final long c;

    public cpz(ew0 ew0Var, ew0 ew0Var2, long j) {
        ew0Var.getClass();
        ew0Var2.getClass();
        this.a = ew0Var;
        this.b = ew0Var2;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("default tab", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail details tab", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("trail details detail tab clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsDetailTabClicked : ", sjk.e(new Pair("default_tab", this.a), new Pair("trail_details_tab", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cpz)) {
            return false;
        }
        cpz cpzVar = (cpz) obj;
        return this.a == cpzVar.a && this.b == cpzVar.b && this.c == cpzVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsDetailTabClickedEvent(default_tab=");
        sb.append(this.a);
        sb.append(", trail_details_tab=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
