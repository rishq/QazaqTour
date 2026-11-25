package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wcm implements sy0, xa0, bzw {
    public final ed0 a;
    public final Double b;
    public final Long c;
    public final Double d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Boolean h;
    public final sl0 i;
    public final Long j;
    public final cm0 k;
    public final String l;
    public final Long m;
    public final Double n;
    public final Double o;
    public final String p;
    public final Long q;
    public final Double r;
    public final Long s;

    public wcm(ed0 ed0Var, Double d, Long l, Double d2, Long l2, Long l3, Long l4, Boolean bool, sl0 sl0Var, Long l5, cm0 cm0Var, String str, Long l6, Double d3, Double d4, String str2, Long l7, Double d5, Long l8) {
        ed0Var.getClass();
        this.a = ed0Var;
        this.b = d;
        this.c = l;
        this.d = d2;
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = bool;
        this.i = sl0Var;
        this.j = l5;
        this.k = cm0Var;
        this.l = str;
        this.m = l6;
        this.n = d3;
        this.o = d4;
        this.p = str2;
        this.q = l7;
        this.r = d5;
        this.s = l8;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("avg distance from trail", new wc0(d.doubleValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        Double d2 = this.d;
        if (d2 != null) {
            linkedHashMapW.put("distance traveled mi", new wc0(d2.doubleValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("download age days", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("final estimate seconds", new jz0(l3.longValue()));
        }
        Long l4 = this.g;
        if (l4 != null) {
            linkedHashMapW.put("initial estimate seconds", new jz0(l4.longValue()));
        }
        linkedHashMapW.put("map downloaded", new gc0(this.h.booleanValue()));
        sl0 sl0Var = this.i;
        if (sl0Var != null) {
            linkedHashMapW.put("method of download", new sz0(sl0Var.getAnalyticsValue()));
        }
        Long l5 = this.j;
        if (l5 != null) {
            linkedHashMapW.put("moving time seconds", new jz0(l5.longValue()));
        }
        cm0 cm0Var = this.k;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        String str = this.l;
        if (str != null) {
            u.C(str, "navigator session id", linkedHashMapW);
        }
        linkedHashMapW.put("off route trigger count", new jz0(this.m.longValue()));
        Double d3 = this.n;
        if (d3 != null) {
            linkedHashMapW.put("recording to trail length ratio", new wc0(d3.doubleValue()));
        }
        Double d4 = this.o;
        if (d4 != null) {
            linkedHashMapW.put("residuals avg", new wc0(d4.doubleValue()));
        }
        String str2 = this.p;
        if (str2 != null) {
            u.C(str2, "smoother version", linkedHashMapW);
        }
        Long l6 = this.q;
        if (l6 != null) {
            linkedHashMapW.put("total duration seconds", new jz0(l6.longValue()));
        }
        Double d5 = this.r;
        if (d5 != null) {
            linkedHashMapW.put("total elevation gain feet", new wc0(d5.doubleValue()));
        }
        Long l7 = this.s;
        if (l7 != null) {
            linkedHashMapW.put("trail id", new jz0(l7.longValue()));
        }
        gb0Var.b("navigator finish tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorFinishTapped : ", sjk.e(new Pair("activity_type", this.a), new Pair("avg_distance_from_trail", this.b), new Pair("battery_percentage_drained_mobile_device", null), new Pair("battery_percentage_drained_wearable", null), new Pair("custom_route_id", this.c), new Pair("distance_from_prev_segment_mi", null), new Pair("distance_traveled_mi", this.d), new Pair("download_age_days", this.e), new Pair("epsilon_pct_above_std_dev", null), new Pair("final_estimate_seconds", this.f), new Pair("has_watch", null), new Pair("initial_estimate_seconds", this.g), new Pair("location_sampling_time", null), new Pair("log_likelihood_pct_above_std_dev", null), new Pair("low_resolution", null), new Pair("map_downloaded", this.h), new Pair("map_type", null), new Pair("method_of_download", this.i), new Pair("moving_time_off_route_seconds", null), new Pair("moving_time_on_route_seconds", null), new Pair("moving_time_seconds", this.j), new Pair("navigator_controls_location", this.k), new Pair("navigator_session_id", this.l), new Pair("off_route_trigger_count", this.m), new Pair("pace_miles_per_hour", null), new Pair("percent_moving_time_off_route", null), new Pair("percent_moving_time_on_route", null), new Pair("pois_off_trail_reached", null), new Pair("pois_on_trail_reached", null), new Pair("recording_to_trail_length_ratio", this.n), new Pair("residuals_avg", this.o), new Pair("residuals_pct_outside_std_dev", null), new Pair("smoother_version", this.p), new Pair("total_distance_miles", null), new Pair("total_duration_seconds", this.q), new Pair("total_elevation_gain_feet", this.r), new Pair("total_elevation_loss", null), new Pair("trail_id", this.s), new Pair("verified_locations_pct", null), new Pair("watch_app_installed", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("activity_type", new sz0(this.a.getAnalyticsValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMap.put("avg_distance_from_trail", new wc0(d.doubleValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("custom_route_id", new jz0(l.longValue()));
        }
        Double d2 = this.d;
        if (d2 != null) {
            linkedHashMap.put("distance_traveled_mi", new wc0(d2.doubleValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMap.put("download_age_days", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMap.put("final_estimate_seconds", new jz0(l3.longValue()));
        }
        Long l4 = this.g;
        if (l4 != null) {
            linkedHashMap.put("initial_estimate_seconds", new jz0(l4.longValue()));
        }
        linkedHashMap.put("map_downloaded", new gc0(this.h.booleanValue()));
        sl0 sl0Var = this.i;
        if (sl0Var != null) {
            linkedHashMap.put("method_of_download", new sz0(sl0Var.getAnalyticsValue()));
        }
        Long l5 = this.j;
        if (l5 != null) {
            linkedHashMap.put("moving_time_seconds", new jz0(l5.longValue()));
        }
        cm0 cm0Var = this.k;
        if (cm0Var != null) {
            linkedHashMap.put("navigator_controls_location", new sz0(cm0Var.getAnalyticsValue()));
        }
        String str = this.l;
        if (str != null) {
            u.C(str, "navigator_session_id", linkedHashMap);
        }
        linkedHashMap.put("off_route_trigger_count", new jz0(this.m.longValue()));
        Double d3 = this.n;
        if (d3 != null) {
            linkedHashMap.put("recording_to_trail_length_ratio", new wc0(d3.doubleValue()));
        }
        Double d4 = this.o;
        if (d4 != null) {
            linkedHashMap.put("residuals_avg", new wc0(d4.doubleValue()));
        }
        String str2 = this.p;
        if (str2 != null) {
            u.C(str2, "smoother_version", linkedHashMap);
        }
        Long l6 = this.q;
        if (l6 != null) {
            linkedHashMap.put("total_duration_seconds", new jz0(l6.longValue()));
        }
        Double d5 = this.r;
        if (d5 != null) {
            linkedHashMap.put("total_elevation_gain_feet", new wc0(d5.doubleValue()));
        }
        Long l7 = this.s;
        if (l7 != null) {
            linkedHashMap.put("trail_id", new jz0(l7.longValue()));
        }
        c6jVar.x("Navigator_Finish_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wcm)) {
            return false;
        }
        wcm wcmVar = (wcm) obj;
        return this.a == wcmVar.a && Intrinsics.f(this.b, wcmVar.b) && Intrinsics.f(this.c, wcmVar.c) && Intrinsics.f(this.d, wcmVar.d) && Intrinsics.f(this.e, wcmVar.e) && Intrinsics.f(this.f, wcmVar.f) && Intrinsics.f(this.g, wcmVar.g) && this.h.equals(wcmVar.h) && this.i == wcmVar.i && Intrinsics.f(this.j, wcmVar.j) && this.k == wcmVar.k && Intrinsics.f(this.l, wcmVar.l) && this.m.equals(wcmVar.m) && Intrinsics.f(this.n, wcmVar.n) && Intrinsics.f(this.o, wcmVar.o) && Intrinsics.f(this.p, wcmVar.p) && Intrinsics.f(this.q, wcmVar.q) && Intrinsics.f(this.r, wcmVar.r) && Intrinsics.f(this.s, wcmVar.s);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 29791;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 961;
        Double d2 = this.d;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 961;
        Long l3 = this.f;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 961;
        Long l4 = this.g;
        int iC = cy3.c(this.h, (iHashCode6 + (l4 == null ? 0 : l4.hashCode())) * 923521, 961);
        sl0 sl0Var = this.i;
        int iHashCode7 = (iC + (sl0Var == null ? 0 : sl0Var.hashCode())) * 29791;
        Long l5 = this.j;
        int iHashCode8 = (iHashCode7 + (l5 == null ? 0 : l5.hashCode())) * 31;
        cm0 cm0Var = this.k;
        int iHashCode9 = (iHashCode8 + (cm0Var == null ? 0 : cm0Var.hashCode())) * 31;
        String str = this.l;
        int iE = coi.e(this.m, (iHashCode9 + (str == null ? 0 : str.hashCode())) * 31, 887503681);
        Double d3 = this.n;
        int iHashCode10 = (iE + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.o;
        int iHashCode11 = (iHashCode10 + (d4 == null ? 0 : d4.hashCode())) * 961;
        String str2 = this.p;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 961;
        Long l6 = this.q;
        int iHashCode13 = (iHashCode12 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Double d5 = this.r;
        int iHashCode14 = (iHashCode13 + (d5 == null ? 0 : d5.hashCode())) * 961;
        Long l7 = this.s;
        return (iHashCode14 + (l7 != null ? l7.hashCode() : 0)) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorFinishTappedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", avg_distance_from_trail=");
        sb.append(this.b);
        sb.append(", battery_percentage_drained_mobile_device=null, battery_percentage_drained_wearable=null, custom_route_id=");
        sb.append(this.c);
        sb.append(", distance_from_prev_segment_mi=null, distance_traveled_mi=");
        sb.append(this.d);
        sb.append(", download_age_days=");
        coi.t(sb, this.e, ", epsilon_pct_above_std_dev=null, final_estimate_seconds=", this.f, ", has_watch=null, initial_estimate_seconds=");
        sb.append(this.g);
        sb.append(", location_sampling_time=null, log_likelihood_pct_above_std_dev=null, low_resolution=null, map_downloaded=");
        sb.append(this.h);
        sb.append(", map_type=null, method_of_download=");
        sb.append(this.i);
        sb.append(", moving_time_off_route_seconds=null, moving_time_on_route_seconds=null, moving_time_seconds=");
        sb.append(this.j);
        sb.append(", navigator_controls_location=");
        sb.append(this.k);
        sb.append(", navigator_session_id=");
        sb.append(this.l);
        sb.append(", off_route_trigger_count=");
        sb.append(this.m);
        sb.append(", pace_miles_per_hour=null, percent_moving_time_off_route=null, percent_moving_time_on_route=null, pois_off_trail_reached=null, pois_on_trail_reached=null, recording_to_trail_length_ratio=");
        sb.append(this.n);
        sb.append(", residuals_avg=");
        sb.append(this.o);
        sb.append(", residuals_pct_outside_std_dev=null, smoother_version=");
        sb.append(this.p);
        sb.append(", total_distance_miles=null, total_duration_seconds=");
        sb.append(this.q);
        sb.append(", total_elevation_gain_feet=");
        sb.append(this.r);
        sb.append(", total_elevation_loss=null, trail_id=");
        return h18.m(sb, this.s, ", verified_locations_pct=null, watch_app_installed=null)");
    }
}
