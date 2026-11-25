package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vcm implements sy0, xa0 {
    public final Double a;
    public final Long b;
    public final mm0 c;
    public final Boolean d;
    public final Long e;
    public final ol0 f;
    public final sl0 g;
    public final Long h;
    public final Boolean i;
    public final Long j;

    public vcm(Double d, Long l, mm0 mm0Var, Boolean bool, Long l2, ol0 ol0Var, sl0 sl0Var, Long l3, Boolean bool2, Long l4) {
        this.a = d;
        this.b = l;
        this.c = mm0Var;
        this.d = bool;
        this.e = l2;
        this.f = ol0Var;
        this.g = sl0Var;
        this.h = l3;
        this.i = bool2;
        this.j = l4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("distance from trailhead", new wc0(d.doubleValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("download age days", new jz0(l.longValue()));
        }
        mm0 mm0Var = this.c;
        if (mm0Var != null) {
            linkedHashMapW.put("entry point", new sz0(mm0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map downloaded", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("map id", new jz0(this.e.longValue()));
        ol0 ol0Var = this.f;
        if (ol0Var != null) {
            linkedHashMapW.put("map type", new sz0(ol0Var.getAnalyticsValue()));
        }
        sl0 sl0Var = this.g;
        if (sl0Var != null) {
            linkedHashMapW.put("method of download", new sz0(sl0Var.getAnalyticsValue()));
        }
        Long l2 = this.h;
        if (l2 != null) {
            linkedHashMapW.put("num pois on trail", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(this.i.booleanValue()));
        Long l3 = this.j;
        if (l3 != null) {
            linkedHashMapW.put("trail id", new jz0(l3.longValue()));
        }
        gb0Var.b("navigator entered", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorEntered : ", sjk.e(new Pair("distance_from_trailhead", this.a), new Pair("download_age_days", this.b), new Pair("entry_point", this.c), new Pair("is_recording", null), new Pair("low_resolution", null), new Pair("map_downloaded", this.d), new Pair("map_id", this.e), new Pair("map_type", this.f), new Pair("method_of_download", this.g), new Pair("num_pois_on_trail", this.h), new Pair("route_loaded", this.i), new Pair("trail_id", this.j)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vcm)) {
            return false;
        }
        vcm vcmVar = (vcm) obj;
        return Intrinsics.f(this.a, vcmVar.a) && Intrinsics.f(this.b, vcmVar.b) && this.c == vcmVar.c && this.d.equals(vcmVar.d) && this.e.equals(vcmVar.e) && this.f == vcmVar.f && this.g == vcmVar.g && Intrinsics.f(this.h, vcmVar.h) && this.i.equals(vcmVar.i) && Intrinsics.f(this.j, vcmVar.j);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        mm0 mm0Var = this.c;
        int iE = coi.e(this.e, cy3.c(this.d, (iHashCode2 + (mm0Var == null ? 0 : mm0Var.hashCode())) * 29791, 31), 31);
        ol0 ol0Var = this.f;
        int iHashCode3 = (iE + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        sl0 sl0Var = this.g;
        int iHashCode4 = (iHashCode3 + (sl0Var == null ? 0 : sl0Var.hashCode())) * 31;
        Long l2 = this.h;
        int iC = cy3.c(this.i, (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31, 31);
        Long l3 = this.j;
        return iC + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorEnteredEvent(distance_from_trailhead=" + this.a + ", download_age_days=" + this.b + ", entry_point=" + this.c + ", is_recording=null, low_resolution=null, map_downloaded=" + this.d + ", map_id=" + this.e + ", map_type=" + this.f + ", method_of_download=" + this.g + ", num_pois_on_trail=" + this.h + ", route_loaded=" + this.i + ", trail_id=" + this.j + ")";
    }
}
