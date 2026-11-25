package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tpm implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final Long c;
    public final Boolean d;
    public final Long e;
    public final ol0 f;
    public final sl0 g;
    public final cm0 h;
    public final Long i;
    public final Long j;
    public final Boolean k;

    public tpm(Long l, Long l2, Long l3, Boolean bool, Long l4, ol0 ol0Var, sl0 sl0Var, cm0 cm0Var, Long l5, Long l6, Boolean bool2, int i) {
        l = (i & 1) != 0 ? null : l;
        l5 = (i & 8192) != 0 ? null : l5;
        l6 = (i & 16384) != 0 ? null : l6;
        this.a = l;
        this.b = l2;
        this.c = l3;
        this.d = bool;
        this.e = l4;
        this.f = ol0Var;
        this.g = sl0Var;
        this.h = cm0Var;
        this.i = l5;
        this.j = l6;
        this.k = bool2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMapW.put("download age days", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("initial estimate seconds", new jz0(this.c.longValue()));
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
        cm0 cm0Var = this.h;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        Long l3 = this.i;
        if (l3 != null) {
            linkedHashMapW.put("num pois in area", new jz0(l3.longValue()));
        }
        Long l4 = this.j;
        if (l4 != null) {
            linkedHashMapW.put("num pois on trail", new jz0(l4.longValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(this.k.booleanValue()));
        gb0Var.b("navigator start tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorStartTapped : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("download_age_days", this.b), new Pair("has_watch", null), new Pair("initial_battery_percentage_mobile_device", null), new Pair("initial_battery_percentage_wearable", null), new Pair("initial_estimate_seconds", this.c), new Pair("low_resolution", null), new Pair("map_downloaded", this.d), new Pair("map_id", this.e), new Pair("map_type", this.f), new Pair("method_of_download", this.g), new Pair("navigator_controls_location", this.h), new Pair("navigator_session_id", null), new Pair("num_pois_in_area", this.i), new Pair("num_pois_on_trail", this.j), new Pair("route_loaded", this.k), new Pair("watch_app_installed", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpm)) {
            return false;
        }
        tpm tpmVar = (tpm) obj;
        return Intrinsics.f(this.a, tpmVar.a) && Intrinsics.f(this.b, tpmVar.b) && this.c.equals(tpmVar.c) && this.d.equals(tpmVar.d) && this.e.equals(tpmVar.e) && this.f == tpmVar.f && this.g == tpmVar.g && this.h == tpmVar.h && Intrinsics.f(this.i, tpmVar.i) && Intrinsics.f(this.j, tpmVar.j) && this.k.equals(tpmVar.k);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iE = coi.e(this.e, cy3.c(this.d, coi.e(this.c, (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 923521, 961), 31), 31);
        ol0 ol0Var = this.f;
        int iHashCode2 = (iE + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        sl0 sl0Var = this.g;
        int iHashCode3 = (iHashCode2 + (sl0Var == null ? 0 : sl0Var.hashCode())) * 31;
        cm0 cm0Var = this.h;
        int iHashCode4 = (iHashCode3 + (cm0Var == null ? 0 : cm0Var.hashCode())) * 961;
        Long l3 = this.i;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.j;
        return cy3.c(this.k, (iHashCode5 + (l4 != null ? l4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("NavigatorStartTappedEvent(custom_route_id=", this.a, ", download_age_days=", this.b, ", has_watch=null, initial_battery_percentage_mobile_device=null, initial_battery_percentage_wearable=null, initial_estimate_seconds=");
        sbD.append(this.c);
        sbD.append(", low_resolution=null, map_downloaded=");
        sbD.append(this.d);
        sbD.append(", map_id=");
        sbD.append(this.e);
        sbD.append(", map_type=");
        sbD.append(this.f);
        sbD.append(", method_of_download=");
        sbD.append(this.g);
        sbD.append(", navigator_controls_location=");
        sbD.append(this.h);
        sbD.append(", navigator_session_id=null, num_pois_in_area=");
        coi.t(sbD, this.i, ", num_pois_on_trail=", this.j, ", route_loaded=");
        sbD.append(this.k);
        sbD.append(", watch_app_installed=null)");
        return sbD.toString();
    }
}
