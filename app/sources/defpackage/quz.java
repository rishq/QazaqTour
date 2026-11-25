package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class quz implements sy0, xa0 {
    public final long a;

    public quz(long j) {
        this.a = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail id", new jz0(this.a));
        gb0Var.b("trail details hero image clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsHeroImageClicked : ", sjk.e(new Pair("trail_id", Long.valueOf(this.a)), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof quz) && this.a == ((quz) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return d6e.j(this.a, "TrailDetailsHeroImageClickedEvent(trail_id=", ", trail_page_type=null)");
    }
}
