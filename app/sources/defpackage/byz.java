package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class byz implements sy0, xa0 {
    public final ayz a;
    public final long b;

    public byz(ayz ayzVar, long j) {
        ayzVar.getClass();
        this.a = ayzVar;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("source", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details permit book clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsPermitBookClicked : ", sjk.e(new Pair("source", this.a), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof byz)) {
            return false;
        }
        byz byzVar = (byz) obj;
        return this.a == byzVar.a && this.b == byzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailDetailsPermitBookClickedEvent(source=" + this.a + ", trail_id=" + this.b + ")";
    }
}
