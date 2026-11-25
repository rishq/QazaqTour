package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a95 implements sy0, xa0 {
    public final gf0 a;
    public final if0 b;
    public final kf0 c;
    public final wd0 d;

    public a95(gf0 gf0Var, if0 if0Var, kf0 kf0Var, wd0 wd0Var) {
        gf0Var.getClass();
        if0Var.getClass();
        kf0Var.getClass();
        this.a = gf0Var;
        this.b = if0Var;
        this.c = kf0Var;
        this.d = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("null action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("null location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("null state", new sz0(this.c.getAnalyticsValue()));
        wd0 wd0Var = this.d;
        if (wd0Var != null) {
            linkedHashMapW.put("tab location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("community null state cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityNullStateCTAClicked : ", sjk.e(new Pair("null_action", this.a), new Pair("null_location", this.b), new Pair("null_state", this.c), new Pair("tab_location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a95)) {
            return false;
        }
        a95 a95Var = (a95) obj;
        return this.a == a95Var.a && this.b == a95Var.b && this.c == a95Var.c && this.d == a95Var.d;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        wd0 wd0Var = this.d;
        return iHashCode + (wd0Var == null ? 0 : wd0Var.hashCode());
    }

    public final String toString() {
        return "CommunityNullStateCTAClickedEvent(null_action=" + this.a + ", null_location=" + this.b + ", null_state=" + this.c + ", tab_location=" + this.d + ")";
    }
}
