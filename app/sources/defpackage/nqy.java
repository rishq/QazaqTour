package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nqy implements sy0, xa0 {
    public final ah0 a;
    public final Long b;

    public nqy(ah0 ah0Var, Long l) {
        ah0Var.getClass();
        this.a = ah0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("device", new sz0(this.a.getAnalyticsValue()));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("third party route export tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThirdPartyRouteExportTapped : ", sjk.e(new Pair("device", this.a), new Pair("is_update", null), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nqy)) {
            return false;
        }
        nqy nqyVar = (nqy) obj;
        return this.a == nqyVar.a && Intrinsics.f(this.b, nqyVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "ThirdPartyRouteExportTappedEvent(device=" + this.a + ", is_update=null, trail_id=" + this.b + ")";
    }
}
