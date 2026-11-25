package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class na5 implements sy0, xa0 {
    public final long a;
    public final List b;
    public final Long c;
    public final String d;
    public final Double e;
    public final String f;
    public final sf0 g;
    public final long h;

    public na5(long j, List list, Long l, String str, Double d, String str2, sf0 sf0Var, long j2) {
        sf0Var.getClass();
        this.a = j;
        this.b = list;
        this.c = l;
        this.d = str;
        this.e = d;
        this.f = str2;
        this.g = sf0Var;
        this.h = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("carousel position", new jz0(this.a));
        List list = this.b;
        if (list != null) {
            linkedHashMapW.put("extra reasons", new ez0(list));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("item position", new jz0(l.longValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "primary reason label", linkedHashMapW);
        }
        Double d = this.e;
        if (d != null) {
            linkedHashMapW.put("primary reason score", new wc0(d.doubleValue()));
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "primary reason type", linkedHashMapW);
        }
        linkedHashMapW.put("profile location", new sz0(this.g.getAnalyticsValue()));
        linkedHashMapW.put("profile user id", new jz0(this.h));
        gb0Var.b("community profile clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityProfileClicked : ", sjk.e(new Pair("carousel_position", Long.valueOf(this.a)), new Pair("extra_reasons", this.b), new Pair("item_position", this.c), new Pair("primary_reason_label", this.d), new Pair("primary_reason_score", this.e), new Pair("primary_reason_type", this.f), new Pair("profile_location", this.g), new Pair("profile_user_id", Long.valueOf(this.h))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na5)) {
            return false;
        }
        na5 na5Var = (na5) obj;
        return this.a == na5Var.a && Intrinsics.f(this.b, na5Var.b) && Intrinsics.f(this.c, na5Var.c) && Intrinsics.f(this.d, na5Var.d) && Intrinsics.f(this.e, na5Var.e) && Intrinsics.f(this.f, na5Var.f) && this.g == na5Var.g && this.h == na5Var.h;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.f;
        return Long.hashCode(this.h) + ((this.g.hashCode() + ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityProfileClickedEvent(carousel_position=");
        sb.append(this.a);
        sb.append(", extra_reasons=");
        sb.append(this.b);
        sb.append(", item_position=");
        sb.append(this.c);
        sb.append(", primary_reason_label=");
        sb.append(this.d);
        sb.append(", primary_reason_score=");
        sb.append(this.e);
        sb.append(", primary_reason_type=");
        sb.append(this.f);
        sb.append(", profile_location=");
        sb.append(this.g);
        sb.append(", profile_user_id=");
        return d6e.r(sb, ")", this.h);
    }
}
