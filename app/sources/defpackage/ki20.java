package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ki20 implements sy0, xa0 {
    public final Boolean a;
    public final qx0 b;

    public ki20(Boolean bool, qx0 qx0Var) {
        this.a = bool;
        this.b = qx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("owned by user", new gc0(this.a.booleanValue()));
        qx0 qx0Var = this.b;
        if (qx0Var != null) {
            linkedHashMapW.put("video location", new sz0(qx0Var.getAnalyticsValue()));
        }
        gb0Var.b("video section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("VideoSectionViewed : ", sjk.e(new Pair("owned_by_user", this.a), new Pair("video_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki20)) {
            return false;
        }
        ki20 ki20Var = (ki20) obj;
        return this.a.equals(ki20Var.a) && this.b == ki20Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qx0 qx0Var = this.b;
        return iHashCode + (qx0Var == null ? 0 : qx0Var.hashCode());
    }

    public final String toString() {
        return "VideoSectionViewedEvent(owned_by_user=" + this.a + ", video_location=" + this.b + ")";
    }
}
