package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qjt implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final Long f;
    public final qr0 g;
    public final Long h;
    public final or0 i;

    public qjt(Long l, String str, String str2, String str3, Long l2, Long l3, qr0 qr0Var, Long l4, or0 or0Var) {
        or0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = l2;
        this.f = l3;
        this.g = qr0Var;
        this.h = l4;
        this.i = or0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("activity id", new jz0(l.longValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "activity type shown", linkedHashMapW);
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "comment shown", linkedHashMapW);
        }
        String str3 = this.d;
        if (str3 != null) {
            u.C(str3, "conditions shown", linkedHashMapW);
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("rating shown", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("review id", new jz0(l3.longValue()));
        }
        qr0 qr0Var = this.g;
        if (qr0Var != null) {
            linkedHashMapW.put("review source", new sz0(qr0Var.getAnalyticsValue()));
        }
        Long l4 = this.h;
        if (l4 != null) {
            linkedHashMapW.put("trail id", new jz0(l4.longValue()));
        }
        linkedHashMapW.put("variant", new sz0(this.i.getAnalyticsValue()));
        gb0Var.b("review form viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFormViewed : ", sjk.e(new Pair("activity_id", this.a), new Pair("activity_type_shown", this.b), new Pair("comment_shown", this.c), new Pair("conditions_shown", this.d), new Pair("rating_shown", this.e), new Pair("review_id", this.f), new Pair("review_source", this.g), new Pair("trail_id", this.h), new Pair("variant", this.i)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qjt)) {
            return false;
        }
        qjt qjtVar = (qjt) obj;
        return Intrinsics.f(this.a, qjtVar.a) && Intrinsics.f(this.b, qjtVar.b) && Intrinsics.f(this.c, qjtVar.c) && Intrinsics.f(this.d, qjtVar.d) && Intrinsics.f(this.e, qjtVar.e) && Intrinsics.f(this.f, qjtVar.f) && this.g == qjtVar.g && Intrinsics.f(this.h, qjtVar.h) && this.i == qjtVar.i;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        qr0 qr0Var = this.g;
        int iHashCode7 = (iHashCode6 + (qr0Var == null ? 0 : qr0Var.hashCode())) * 31;
        Long l4 = this.h;
        return this.i.hashCode() + ((iHashCode7 + (l4 != null ? l4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ReviewFormViewedEvent(activity_id=", this.a, ", activity_type_shown=", this.b, ", comment_shown=");
        rr4.B(sbG, this.c, ", conditions_shown=", this.d, ", rating_shown=");
        coi.t(sbG, this.e, ", review_id=", this.f, ", review_source=");
        sbG.append(this.g);
        sbG.append(", trail_id=");
        sbG.append(this.h);
        sbG.append(", variant=");
        sbG.append(this.i);
        sbG.append(")");
        return sbG.toString();
    }
}
