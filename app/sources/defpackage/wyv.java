package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wyv implements sy0, xa0, bzw {
    public final Double a;
    public final Long b;
    public final Long c;
    public final ed0 d;
    public final String e;
    public final String f;
    public final am0 g;
    public final Long h;
    public final Boolean i;
    public final String j;
    public final String k;
    public final qq0 l;
    public final String m;
    public final us0 n;
    public final ys0 o;

    public wyv(Double d, Long l, Long l2, ed0 ed0Var, String str, String str2, am0 am0Var, Long l3, Boolean bool, String str3, String str4, qq0 qq0Var, String str5, us0 us0Var, ys0 ys0Var, int i) {
        Double d2 = (i & 1) != 0 ? null : d;
        Long l4 = (i & 2) != 0 ? null : l;
        Long l5 = (i & 4) != 0 ? null : l2;
        ed0 ed0Var2 = (i & 8) != 0 ? null : ed0Var;
        String str6 = (i & 32) != 0 ? null : str;
        String str7 = (i & 64) != 0 ? null : str2;
        am0 am0Var2 = (i & 128) != 0 ? null : am0Var;
        Long l6 = (i & 256) != 0 ? null : l3;
        Boolean bool2 = (i & 1024) != 0 ? null : bool;
        String str8 = (i & 2048) != 0 ? null : str3;
        String str9 = (i & 4096) != 0 ? null : str4;
        qq0 qq0Var2 = (i & 8192) != 0 ? null : qq0Var;
        String str10 = (i & 16384) != 0 ? null : str5;
        us0 us0Var2 = (i & 32768) != 0 ? null : us0Var;
        ys0 ys0Var2 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? null : ys0Var;
        this.a = d2;
        this.b = l4;
        this.c = l5;
        this.d = ed0Var2;
        this.e = str6;
        this.f = str7;
        this.g = am0Var2;
        this.h = l6;
        this.i = bool2;
        this.j = str8;
        this.k = str9;
        this.l = qq0Var2;
        this.m = str10;
        this.n = us0Var2;
        this.o = ys0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("activity distance miles", new wc0(d.doubleValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("activity elevation gain feet", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("activity moving time duration seconds", new jz0(l2.longValue()));
        }
        ed0 ed0Var = this.d;
        if (ed0Var != null) {
            linkedHashMapW.put("activity type", new sz0(ed0Var.getAnalyticsValue()));
        }
        String str = this.e;
        if (str != null) {
            u.C(str, "id", linkedHashMapW);
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "inspirational list type", linkedHashMapW);
        }
        am0 am0Var = this.g;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        Long l3 = this.h;
        if (l3 != null) {
            linkedHashMapW.put("num pages available", new jz0(l3.longValue()));
        }
        Boolean bool = this.i;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        String str3 = this.j;
        if (str3 != null) {
            u.C(str3, "owner id", linkedHashMapW);
        }
        String str4 = this.k;
        if (str4 != null) {
            u.C(str4, "page slug", linkedHashMapW);
        }
        qq0 qq0Var = this.l;
        if (qq0Var != null) {
            linkedHashMapW.put("recap frame", new sz0(qq0Var.getAnalyticsValue()));
        }
        String str5 = this.m;
        if (str5 != null) {
            u.C(str5, "recording id", linkedHashMapW);
        }
        us0 us0Var = this.n;
        if (us0Var != null) {
            linkedHashMapW.put("share location", new sz0(us0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.o;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        gb0Var.b("shared displayed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareDisplayed : ", sjk.e(new Pair("activity_distance_miles", this.a), new Pair("activity_elevation_gain_feet", this.b), new Pair("activity_moving_time_duration_seconds", this.c), new Pair("activity_type", this.d), new Pair("entry_point", null), new Pair("id", this.e), new Pair("inspirational_list_type", this.f), new Pair("navigated_from", this.g), new Pair("num_pages_available", this.h), new Pair("num_park_stamps", null), new Pair("owned_by_user", this.i), new Pair("owner_id", this.j), new Pair("page_slug", this.k), new Pair("recap_frame", this.l), new Pair("recording_id", this.m), new Pair("share_location", this.n), new Pair("source", this.o), new Pair("trail_page_type", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Double d = this.a;
        if (d != null) {
            linkedHashMap.put("activity_distance_miles", new wc0(d.doubleValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMap.put("activity_elevation_gain_feet", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMap.put("activity_moving_time_duration_seconds", new jz0(l2.longValue()));
        }
        ed0 ed0Var = this.d;
        if (ed0Var != null) {
            linkedHashMap.put("activity_type", new sz0(ed0Var.getAnalyticsValue()));
        }
        String str = this.e;
        if (str != null) {
            u.C(str, "id", linkedHashMap);
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "inspirational_list_type", linkedHashMap);
        }
        am0 am0Var = this.g;
        if (am0Var != null) {
            linkedHashMap.put("navigated_from", new sz0(am0Var.getAnalyticsValue()));
        }
        Long l3 = this.h;
        if (l3 != null) {
            linkedHashMap.put("num_pages_available", new jz0(l3.longValue()));
        }
        Boolean bool = this.i;
        if (bool != null) {
            linkedHashMap.put("owned_by_user", new gc0(bool.booleanValue()));
        }
        String str3 = this.j;
        if (str3 != null) {
            u.C(str3, "owner_id", linkedHashMap);
        }
        String str4 = this.k;
        if (str4 != null) {
            u.C(str4, "page_slug", linkedHashMap);
        }
        qq0 qq0Var = this.l;
        if (qq0Var != null) {
            linkedHashMap.put("recap_frame", new sz0(qq0Var.getAnalyticsValue()));
        }
        String str5 = this.m;
        if (str5 != null) {
            u.C(str5, "recording_id", linkedHashMap);
        }
        us0 us0Var = this.n;
        if (us0Var != null) {
            linkedHashMap.put("share_location", new sz0(us0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.o;
        if (ys0Var != null) {
            linkedHashMap.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        c6jVar.x("Share_Displayed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wyv)) {
            return false;
        }
        wyv wyvVar = (wyv) obj;
        return Intrinsics.f(this.a, wyvVar.a) && Intrinsics.f(this.b, wyvVar.b) && Intrinsics.f(this.c, wyvVar.c) && this.d == wyvVar.d && Intrinsics.f(this.e, wyvVar.e) && Intrinsics.f(this.f, wyvVar.f) && this.g == wyvVar.g && Intrinsics.f(this.h, wyvVar.h) && Intrinsics.f(this.i, wyvVar.i) && Intrinsics.f(this.j, wyvVar.j) && Intrinsics.f(this.k, wyvVar.k) && this.l == wyvVar.l && Intrinsics.f(this.m, wyvVar.m) && this.n == wyvVar.n && this.o == wyvVar.o;
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        ed0 ed0Var = this.d;
        int iHashCode4 = (iHashCode3 + (ed0Var == null ? 0 : ed0Var.hashCode())) * 961;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        am0 am0Var = this.g;
        int iHashCode7 = (iHashCode6 + (am0Var == null ? 0 : am0Var.hashCode())) * 31;
        Long l3 = this.h;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 961;
        Boolean bool = this.i;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        qq0 qq0Var = this.l;
        int iHashCode12 = (iHashCode11 + (qq0Var == null ? 0 : qq0Var.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        us0 us0Var = this.n;
        int iHashCode14 = (iHashCode13 + (us0Var == null ? 0 : us0Var.hashCode())) * 31;
        ys0 ys0Var = this.o;
        return (iHashCode14 + (ys0Var != null ? ys0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareDisplayedEvent(activity_distance_miles=");
        sb.append(this.a);
        sb.append(", activity_elevation_gain_feet=");
        sb.append(this.b);
        sb.append(", activity_moving_time_duration_seconds=");
        sb.append(this.c);
        sb.append(", activity_type=");
        sb.append(this.d);
        sb.append(", entry_point=null, id=");
        rr4.B(sb, this.e, ", inspirational_list_type=", this.f, ", navigated_from=");
        sb.append(this.g);
        sb.append(", num_pages_available=");
        sb.append(this.h);
        sb.append(", num_park_stamps=null, owned_by_user=");
        phd.m(sb, this.i, ", owner_id=", this.j, ", page_slug=");
        sb.append(this.k);
        sb.append(", recap_frame=");
        sb.append(this.l);
        sb.append(", recording_id=");
        sb.append(this.m);
        sb.append(", share_location=");
        sb.append(this.n);
        sb.append(", source=");
        sb.append(this.o);
        sb.append(", trail_page_type=null)");
        return sb.toString();
    }
}
