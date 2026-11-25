package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d200 implements sy0, xa0 {
    public final uw0 a;
    public final ww0 b;
    public final yw0 c;
    public final long d;

    public d200(uw0 uw0Var, ww0 ww0Var, yw0 yw0Var, long j) {
        uw0Var.getClass();
        ww0Var.getClass();
        yw0Var.getClass();
        this.a = uw0Var;
        this.b = ww0Var;
        this.c = yw0Var;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("button highlighted", new gc0(false));
        linkedHashMapW.put("cta location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("cta text", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("cta type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("sign up modal experiment variant", new sz0(""));
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("trail details static map clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsStaticMapClicked : ", sjk.e(new Pair("button_highlighted", Boolean.FALSE), new Pair("cta_location", this.a), new Pair("cta_text", this.b), new Pair("cta_type", this.c), new Pair("sign_up_modal_experiment_variant", ""), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d200)) {
            return false;
        }
        d200 d200Var = (d200) obj;
        return this.a == d200Var.a && this.b == d200Var.b && this.c == d200Var.c && this.d == d200Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(false) * 31)) * 31)) * 31)) * 961);
    }

    public final String toString() {
        return "TrailDetailsStaticMapClickedEvent(button_highlighted=false, cta_location=" + this.a + ", cta_text=" + this.b + ", cta_type=" + this.c + ", sign_up_modal_experiment_variant=, trail_id=" + this.d + ")";
    }
}
