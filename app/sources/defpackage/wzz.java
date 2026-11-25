package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wzz implements sy0, xa0 {
    public final Boolean a;
    public final long b;

    public wzz(long j, Boolean bool) {
        this.a = bool;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("review gpt summary displayed", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details reviews section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsReviewsSectionViewed : ", sjk.e(new Pair("review_gpt_summary_displayed", this.a), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wzz)) {
            return false;
        }
        wzz wzzVar = (wzz) obj;
        return this.a.equals(wzzVar.a) && this.b == wzzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailDetailsReviewsSectionViewedEvent(review_gpt_summary_displayed=" + this.a + ", trail_id=" + this.b + ")";
    }
}
