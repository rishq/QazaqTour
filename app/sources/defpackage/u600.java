package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u600 implements sy0, xa0 {
    public final Boolean a;
    public final ww0 b;
    public final sw0 c;
    public final long d;

    public u600(Boolean bool, ww0 ww0Var, sw0 sw0Var, long j) {
        this.a = bool;
        this.b = ww0Var;
        this.c = sw0Var;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("button highlighted", new gc0(this.a.booleanValue()));
        ww0 ww0Var = this.b;
        if (ww0Var != null) {
            linkedHashMapW.put("cta text", new sz0(ww0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail download location", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("trail download button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDownloadButtonTapped : ", sjk.e(new Pair("button_highlighted", this.a), new Pair("cta_text", this.b), new Pair("trail_download_location", this.c), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u600)) {
            return false;
        }
        u600 u600Var = (u600) obj;
        return this.a.equals(u600Var.a) && this.b == u600Var.b && this.c == u600Var.c && this.d == u600Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ww0 ww0Var = this.b;
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((iHashCode + (ww0Var == null ? 0 : ww0Var.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TrailDownloadButtonTappedEvent(button_highlighted=" + this.a + ", cta_text=" + this.b + ", trail_download_location=" + this.c + ", trail_id=" + this.d + ")";
    }
}
