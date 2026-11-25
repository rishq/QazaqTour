package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ppm implements sy0, xa0 {
    public final qm0 a;
    public final sm0 b;
    public final Long c;

    public ppm(qm0 qm0Var, sm0 sm0Var, Long l) {
        this.a = qm0Var;
        this.b = sm0Var;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        qm0 qm0Var = this.a;
        if (qm0Var != null) {
            linkedHashMapW.put("modal subcategory", new sz0(qm0Var.getAnalyticsValue()));
        }
        sm0 sm0Var = this.b;
        if (sm0Var != null) {
            linkedHashMapW.put("modal type", new sz0(sm0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.c.longValue()));
        gb0Var.b("navigator spotty service modal download tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSpottyServiceModalDownloadTapped : ", sjk.e(new Pair("modal_subcategory", this.a), new Pair("modal_type", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ppm)) {
            return false;
        }
        ppm ppmVar = (ppm) obj;
        return this.a == ppmVar.a && this.b == ppmVar.b && this.c.equals(ppmVar.c);
    }

    public final int hashCode() {
        qm0 qm0Var = this.a;
        int iHashCode = (qm0Var == null ? 0 : qm0Var.hashCode()) * 31;
        sm0 sm0Var = this.b;
        return this.c.hashCode() + ((iHashCode + (sm0Var != null ? sm0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorSpottyServiceModalDownloadTappedEvent(modal_subcategory=");
        sb.append(this.a);
        sb.append(", modal_type=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
