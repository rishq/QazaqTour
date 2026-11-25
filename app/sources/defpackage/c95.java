package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c95 implements sy0, xa0 {
    public final if0 a;
    public final kf0 b;
    public final wd0 c;

    public c95(if0 if0Var, kf0 kf0Var, wd0 wd0Var) {
        if0Var.getClass();
        kf0Var.getClass();
        this.a = if0Var;
        this.b = kf0Var;
        this.c = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("null location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("null state", new sz0(this.b.getAnalyticsValue()));
        wd0 wd0Var = this.c;
        if (wd0Var != null) {
            linkedHashMapW.put("tab location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("community null state viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityNullStateViewed : ", sjk.e(new Pair("null_location", this.a), new Pair("null_state", this.b), new Pair("tab_location", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c95)) {
            return false;
        }
        c95 c95Var = (c95) obj;
        return this.a == c95Var.a && this.b == c95Var.b && this.c == c95Var.c;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        wd0 wd0Var = this.c;
        return iHashCode + (wd0Var == null ? 0 : wd0Var.hashCode());
    }

    public final String toString() {
        return "CommunityNullStateViewedEvent(null_location=" + this.a + ", null_state=" + this.b + ", tab_location=" + this.c + ")";
    }
}
