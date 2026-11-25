package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g55 implements sy0, xa0, w2d {
    public final String a;
    public final Long b;
    public final List c;
    public final oe0 d;
    public final Long e;
    public final String f;
    public final Double g;
    public final String h;
    public final ue0 i;
    public final String j;
    public final String k;

    public g55(String str, Long l, List list, oe0 oe0Var, Long l2, String str2, Double d, String str3, ue0 ue0Var, String str4, String str5) {
        str.getClass();
        oe0Var.getClass();
        ue0Var.getClass();
        this.a = str;
        this.b = l;
        this.c = list;
        this.d = oe0Var;
        this.e = l2;
        this.f = str2;
        this.g = d;
        this.h = str3;
        this.i = ue0Var;
        this.j = str4;
        this.k = str5;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", new sz0(this.a));
        Long l = this.b;
        if (l != null) {
            linkedHashMap.put("carousel_position", new jz0(l.longValue()));
        }
        List list = this.c;
        if (list != null) {
            linkedHashMap.put("extra_reasons", new ez0(list));
        }
        linkedHashMap.put("item_location", new sz0(this.d.getAnalyticsValue()));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMap.put("item_position", new jz0(l2.longValue()));
        }
        String str = this.f;
        if (str != null) {
            u.C(str, "primary_reason_label", linkedHashMap);
        }
        Double d = this.g;
        if (d != null) {
            linkedHashMap.put("primary_reason_score", new wc0(d.doubleValue()));
        }
        String str2 = this.h;
        if (str2 != null) {
            u.C(str2, "primary_reason_type", linkedHashMap);
        }
        linkedHashMap.put("relationship_action", new sz0(this.i.getAnalyticsValue()));
        String str3 = this.j;
        if (str3 != null) {
            u.C(str3, "source_user_id", linkedHashMap);
        }
        String str4 = this.k;
        if (str4 != null) {
            u.C(str4, "target_user_id", linkedHashMap);
        }
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Community_Connect_Action_Selected", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action", new sz0(this.a));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("carousel position", new jz0(l.longValue()));
        }
        List list = this.c;
        if (list != null) {
            linkedHashMapW.put("extra reasons", new ez0(list));
        }
        linkedHashMapW.put("item location", new sz0(this.d.getAnalyticsValue()));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("item position", new jz0(l2.longValue()));
        }
        String str = this.f;
        if (str != null) {
            u.C(str, "primary reason label", linkedHashMapW);
        }
        Double d = this.g;
        if (d != null) {
            linkedHashMapW.put("primary reason score", new wc0(d.doubleValue()));
        }
        String str2 = this.h;
        if (str2 != null) {
            u.C(str2, "primary reason type", linkedHashMapW);
        }
        linkedHashMapW.put("relationship action", new sz0(this.i.getAnalyticsValue()));
        String str3 = this.j;
        if (str3 != null) {
            u.C(str3, "source user id", linkedHashMapW);
        }
        String str4 = this.k;
        if (str4 != null) {
            u.C(str4, "target user id", linkedHashMapW);
        }
        gb0Var.b("community connect action selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityConnectActionSelected : ", sjk.e(new Pair("action", this.a), new Pair("carousel_position", this.b), new Pair("extra_reasons", this.c), new Pair("item_location", this.d), new Pair("item_position", this.e), new Pair("primary_reason_label", this.f), new Pair("primary_reason_score", this.g), new Pair("primary_reason_type", this.h), new Pair("relationship_action", this.i), new Pair("source_user_id", this.j), new Pair("target_user_id", this.k)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g55)) {
            return false;
        }
        g55 g55Var = (g55) obj;
        return Intrinsics.f(this.a, g55Var.a) && Intrinsics.f(this.b, g55Var.b) && Intrinsics.f(this.c, g55Var.c) && this.d == g55Var.d && Intrinsics.f(this.e, g55Var.e) && Intrinsics.f(this.f, g55Var.f) && Intrinsics.f(this.g, g55Var.g) && Intrinsics.f(this.h, g55Var.h) && this.i == g55Var.i && Intrinsics.f(this.j, g55Var.j) && Intrinsics.f(this.k, g55Var.k);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        Long l2 = this.e;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.g;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode7 = (this.i.hashCode() + ((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.j;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("CommunityConnectActionSelectedEvent(action=", this.a, ", carousel_position=", this.b, ", extra_reasons=");
        sbH.append(this.c);
        sbH.append(", item_location=");
        sbH.append(this.d);
        sbH.append(", item_position=");
        h18.s(sbH, this.e, ", primary_reason_label=", this.f, ", primary_reason_score=");
        sbH.append(this.g);
        sbH.append(", primary_reason_type=");
        sbH.append(this.h);
        sbH.append(", relationship_action=");
        sbH.append(this.i);
        sbH.append(", source_user_id=");
        sbH.append(this.j);
        sbH.append(", target_user_id=");
        return u.p(sbH, this.k, ")");
    }
}
