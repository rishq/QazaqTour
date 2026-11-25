package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r0o implements sy0, xa0 {
    public final Boolean a;
    public final ko0 b;

    public r0o(Boolean bool, ko0 ko0Var) {
        this.a = bool;
        this.b = ko0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("route line hidden", new gc0(this.a.booleanValue()));
        ko0 ko0Var = this.b;
        if (ko0Var != null) {
            linkedHashMapW.put("screen", new sz0(ko0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("watermark shown", new gc0(true));
        gb0Var.b("offline blank map viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OfflineBlankMapViewed : ", sjk.e(new Pair("route_line_hidden", this.a), new Pair("screen", this.b), new Pair("watermark_shown", Boolean.TRUE)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0o)) {
            return false;
        }
        r0o r0oVar = (r0o) obj;
        if (!this.a.equals(r0oVar.a) || this.b != r0oVar.b) {
            return false;
        }
        Object obj2 = Boolean.TRUE;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ko0 ko0Var = this.b;
        return Boolean.TRUE.hashCode() + ((iHashCode + (ko0Var == null ? 0 : ko0Var.hashCode())) * 31);
    }

    public final String toString() {
        return "OfflineBlankMapViewedEvent(route_line_hidden=" + this.a + ", screen=" + this.b + ", watermark_shown=" + Boolean.TRUE + ")";
    }
}
