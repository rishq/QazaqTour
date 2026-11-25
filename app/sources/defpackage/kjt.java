package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kjt implements sy0, xa0, bzw {
    public final List a;
    public final ed0 b;
    public final List c;
    public final Boolean d;
    public final gr0 e;
    public final Boolean f;
    public final Boolean g;
    public final Boolean h;
    public final Long i;
    public final Boolean j;
    public final qr0 k;
    public final Long l;
    public final List m;
    public final Boolean n;
    public final Long o;
    public final Boolean p;
    public final Long q;
    public final String r;

    public kjt(List list, ed0 ed0Var, List list2, Boolean bool, gr0 gr0Var, Boolean bool2, Boolean bool3, Boolean bool4, Long l, Boolean bool5, qr0 qr0Var, Long l2, List list3, Boolean bool6, Long l3, Boolean bool7, Long l4, String str, int i) {
        ed0Var = (i & 2) != 0 ? null : ed0Var;
        bool = (i & 8) != 0 ? null : bool;
        bool2 = (i & 32) != 0 ? null : bool2;
        Boolean bool8 = (i & 128) != 0 ? null : bool4;
        Boolean bool9 = (i & 512) != 0 ? null : bool5;
        Boolean bool10 = (i & 8192) != 0 ? null : bool6;
        Boolean bool11 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0 ? bool7 : null;
        this.a = list;
        this.b = ed0Var;
        this.c = list2;
        this.d = bool;
        this.e = gr0Var;
        this.f = bool2;
        this.g = bool3;
        this.h = bool8;
        this.i = l;
        this.j = bool9;
        this.k = qr0Var;
        this.l = l2;
        this.m = list3;
        this.n = bool10;
        this.o = l3;
        this.p = bool11;
        this.q = l4;
        this.r = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((gr0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "access chips selected");
        }
        ed0 ed0Var = this.b;
        if (ed0Var != null) {
            linkedHashMapW.put("activity type", new sz0(ed0Var.getAnalyticsValue()));
        }
        List list3 = this.c;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((gr0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "conditions chips selected");
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMapW.put("conditions chips submitted", new gc0(bool.booleanValue()));
        }
        gr0 gr0Var = this.e;
        if (gr0Var != null) {
            linkedHashMapW.put("difficulty", new sz0(gr0Var.getAnalyticsValue()));
        }
        Boolean bool2 = this.f;
        if (bool2 != null) {
            linkedHashMapW.put("difficulty chips submitted", new gc0(bool2.booleanValue()));
        }
        linkedHashMapW.put("has custom name", new gc0(this.g.booleanValue()));
        Boolean bool3 = this.h;
        if (bool3 != null) {
            linkedHashMapW.put("issue reported", new gc0(bool3.booleanValue()));
        }
        linkedHashMapW.put("num photos", new jz0(this.i.longValue()));
        Boolean bool4 = this.j;
        if (bool4 != null) {
            linkedHashMapW.put("parking chips submitted", new gc0(bool4.booleanValue()));
        }
        qr0 qr0Var = this.k;
        if (qr0Var != null) {
            linkedHashMapW.put("review source", new sz0(qr0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("review star rating", new jz0(this.l.longValue()));
        List list5 = this.m;
        if (list5 != null) {
            List list6 = list5;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((gr0) it3.next()).getAnalyticsValue());
            }
            rr4.D(arrayList3, linkedHashMapW, "star chips selected");
        }
        Boolean bool5 = this.n;
        if (bool5 != null) {
            linkedHashMapW.put("star chips submitted", new gc0(bool5.booleanValue()));
        }
        linkedHashMapW.put("text review length", new jz0(this.o.longValue()));
        Boolean bool6 = this.p;
        if (bool6 != null) {
            linkedHashMapW.put("thanks displayed", new gc0(bool6.booleanValue()));
        }
        Long l = this.q;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        String str = this.r;
        if (str != null) {
            u.C(str, "trip name", linkedHashMapW);
        }
        gb0Var.b("review flow submitted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowSubmitted : ", sjk.e(new Pair("access_chips_selected", this.a), new Pair("activity_type", this.b), new Pair("conditions_chips_selected", this.c), new Pair("conditions_chips_submitted", this.d), new Pair("difficulty", this.e), new Pair("difficulty_chips_submitted", this.f), new Pair("has_custom_name", this.g), new Pair("issue_reported", this.h), new Pair("num_photos", this.i), new Pair("parking_chips_submitted", this.j), new Pair("review_source", this.k), new Pair("review_star_rating", this.l), new Pair("star_chips_selected", this.m), new Pair("star_chips_submitted", this.n), new Pair("submit_method", null), new Pair("text_review_length", this.o), new Pair("thanks_displayed", this.p), new Pair("trail_id", this.q), new Pair("trip_name", this.r)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = this.a;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((gr0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "access_chips_selected");
        }
        ed0 ed0Var = this.b;
        if (ed0Var != null) {
            linkedHashMap.put("activity_type", new sz0(ed0Var.getAnalyticsValue()));
        }
        List list3 = this.c;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((gr0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMap, "conditions_chips_selected");
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMap.put("conditions_chips_submitted", new gc0(bool.booleanValue()));
        }
        gr0 gr0Var = this.e;
        if (gr0Var != null) {
            linkedHashMap.put("difficulty", new sz0(gr0Var.getAnalyticsValue()));
        }
        Boolean bool2 = this.f;
        if (bool2 != null) {
            linkedHashMap.put("difficulty_chips_submitted", new gc0(bool2.booleanValue()));
        }
        linkedHashMap.put("has_custom_name", new gc0(this.g.booleanValue()));
        Boolean bool3 = this.h;
        if (bool3 != null) {
            linkedHashMap.put("issue_reported", new gc0(bool3.booleanValue()));
        }
        linkedHashMap.put("num_photos", new jz0(this.i.longValue()));
        Boolean bool4 = this.j;
        if (bool4 != null) {
            linkedHashMap.put("parking_chips_submitted", new gc0(bool4.booleanValue()));
        }
        qr0 qr0Var = this.k;
        if (qr0Var != null) {
            linkedHashMap.put("review_source", new sz0(qr0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("review_star_rating", new jz0(this.l.longValue()));
        List list5 = this.m;
        if (list5 != null) {
            List list6 = list5;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((gr0) it3.next()).getAnalyticsValue());
            }
            rr4.D(arrayList3, linkedHashMap, "star_chips_selected");
        }
        Boolean bool5 = this.n;
        if (bool5 != null) {
            linkedHashMap.put("star_chips_submitted", new gc0(bool5.booleanValue()));
        }
        linkedHashMap.put("text_review_length", new jz0(this.o.longValue()));
        Boolean bool6 = this.p;
        if (bool6 != null) {
            linkedHashMap.put("thanks_displayed", new gc0(bool6.booleanValue()));
        }
        Long l = this.q;
        if (l != null) {
            linkedHashMap.put("trail_id", new jz0(l.longValue()));
        }
        String str = this.r;
        if (str != null) {
            u.C(str, "trip_name", linkedHashMap);
        }
        c6jVar.x("Review_Flow_Submitted", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kjt)) {
            return false;
        }
        kjt kjtVar = (kjt) obj;
        return Intrinsics.f(this.a, kjtVar.a) && this.b == kjtVar.b && Intrinsics.f(this.c, kjtVar.c) && Intrinsics.f(this.d, kjtVar.d) && this.e == kjtVar.e && Intrinsics.f(this.f, kjtVar.f) && this.g.equals(kjtVar.g) && Intrinsics.f(this.h, kjtVar.h) && this.i.equals(kjtVar.i) && Intrinsics.f(this.j, kjtVar.j) && this.k == kjtVar.k && this.l.equals(kjtVar.l) && Intrinsics.f(this.m, kjtVar.m) && Intrinsics.f(this.n, kjtVar.n) && this.o.equals(kjtVar.o) && Intrinsics.f(this.p, kjtVar.p) && Intrinsics.f(this.q, kjtVar.q) && Intrinsics.f(this.r, kjtVar.r);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ed0 ed0Var = this.b;
        int iHashCode2 = (iHashCode + (ed0Var == null ? 0 : ed0Var.hashCode())) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        gr0 gr0Var = this.e;
        int iHashCode5 = (iHashCode4 + (gr0Var == null ? 0 : gr0Var.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iC = cy3.c(this.g, (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31, 31);
        Boolean bool3 = this.h;
        int iE = coi.e(this.i, (iC + (bool3 == null ? 0 : bool3.hashCode())) * 31, 31);
        Boolean bool4 = this.j;
        int iHashCode6 = (iE + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        qr0 qr0Var = this.k;
        int iE2 = coi.e(this.l, (iHashCode6 + (qr0Var == null ? 0 : qr0Var.hashCode())) * 31, 31);
        List list3 = this.m;
        int iHashCode7 = (iE2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool5 = this.n;
        int iE3 = coi.e(this.o, (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 961, 31);
        Boolean bool6 = this.p;
        int iHashCode8 = (iE3 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l = this.q;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.r;
        return iHashCode9 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowSubmittedEvent(access_chips_selected=");
        sb.append(this.a);
        sb.append(", activity_type=");
        sb.append(this.b);
        sb.append(", conditions_chips_selected=");
        sb.append(this.c);
        sb.append(", conditions_chips_submitted=");
        sb.append(this.d);
        sb.append(", difficulty=");
        sb.append(this.e);
        sb.append(", difficulty_chips_submitted=");
        sb.append(this.f);
        sb.append(", has_custom_name=");
        coi.s(sb, this.g, ", issue_reported=", this.h, ", num_photos=");
        sb.append(this.i);
        sb.append(", parking_chips_submitted=");
        sb.append(this.j);
        sb.append(", review_source=");
        sb.append(this.k);
        sb.append(", review_star_rating=");
        sb.append(this.l);
        sb.append(", star_chips_selected=");
        sb.append(this.m);
        sb.append(", star_chips_submitted=");
        sb.append(this.n);
        sb.append(", submit_method=null, text_review_length=");
        sb.append(this.o);
        sb.append(", thanks_displayed=");
        sb.append(this.p);
        sb.append(", trail_id=");
        sb.append(this.q);
        sb.append(", trip_name=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
