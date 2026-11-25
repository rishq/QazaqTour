package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s130 implements sy0, xa0 {
    public final Boolean a;
    public final Long b;
    public final aw0 c;

    public s130(Boolean bool, Long l, aw0 aw0Var) {
        this.a = bool;
        this.b = l;
        this.c = aw0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is on first install", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("trail id", new jz0(this.b.longValue()));
        aw0 aw0Var = this.c;
        if (aw0Var != null) {
            linkedHashMapW.put("web to app action", new sz0(aw0Var.getAnalyticsValue()));
        }
        gb0Var.b("webto app event opened", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("WebtoAppEventOpened : ", sjk.e(new Pair("is_on_first_install", this.a), new Pair("trail_id", this.b), new Pair("web_to_app_action", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s130)) {
            return false;
        }
        s130 s130Var = (s130) obj;
        return this.a.equals(s130Var.a) && this.b.equals(s130Var.b) && this.c == s130Var.c;
    }

    public final int hashCode() {
        int iE = coi.e(this.b, this.a.hashCode() * 31, 31);
        aw0 aw0Var = this.c;
        return iE + (aw0Var == null ? 0 : aw0Var.hashCode());
    }

    public final String toString() {
        return "WebtoAppEventOpenedEvent(is_on_first_install=" + this.a + ", trail_id=" + this.b + ", web_to_app_action=" + this.c + ")";
    }
}
