package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wry implements sy0, xa0 {
    public final kl0 a;
    public final Long b;

    public wry(kl0 kl0Var, Long l) {
        this.a = kl0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("three d map button clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThreeDMapButtonClicked : ", sjk.e(new Pair("map_location", this.a), new Pair("navigator_controls_location", null), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wry)) {
            return false;
        }
        wry wryVar = (wry) obj;
        return this.a == wryVar.a && Intrinsics.f(this.b, wryVar.b);
    }

    public final int hashCode() {
        kl0 kl0Var = this.a;
        int iHashCode = (kl0Var == null ? 0 : kl0Var.hashCode()) * 961;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ThreeDMapButtonClickedEvent(map_location=" + this.a + ", navigator_controls_location=null, trail_id=" + this.b + ")";
    }
}
