package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmw implements sy0, xa0 {
    public final kh0 a;
    public final Long b;

    public gmw(kh0 kh0Var, Long l) {
        kh0Var.getClass();
        this.a = kh0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("num trails", new jz0(this.b.longValue()));
        gb0Var.b("smart download section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartDownloadSectionViewed : ", sjk.e(new Pair("download_location", this.a), new Pair("num_trails", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gmw)) {
            return false;
        }
        gmw gmwVar = (gmw) obj;
        return this.a == gmwVar.a && this.b.equals(gmwVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SmartDownloadSectionViewedEvent(download_location=" + this.a + ", num_trails=" + this.b + ")";
    }
}
