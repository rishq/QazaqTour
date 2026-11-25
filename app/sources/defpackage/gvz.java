package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gvz implements sy0, xa0 {
    public final long a;
    public final ArrayList b;
    public final long c;

    public gvz(long j, ArrayList arrayList, long j2) {
        this.a = j;
        this.b = arrayList;
        this.c = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("highlight count", new jz0(this.a));
        linkedHashMapW.put("highlight types", new ez0(this.b));
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("trail details highlights viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsHighlightsViewed : ", sjk.e(new Pair("highlight_count", Long.valueOf(this.a)), new Pair("highlight_types", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvz)) {
            return false;
        }
        gvz gvzVar = (gvz) obj;
        return this.a == gvzVar.a && this.b.equals(gvzVar.b) && this.c == gvzVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + jwo.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsHighlightsViewedEvent(highlight_count=");
        sb.append(this.a);
        sb.append(", highlight_types=");
        sb.append(this.b);
        return hza.c(this.c, ", trail_id=", ")", sb);
    }
}
