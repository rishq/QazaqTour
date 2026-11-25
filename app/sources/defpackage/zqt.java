package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zqt implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final mr0 k;
    public final or0 l;

    public zqt(Long l, String str, String str2, String str3, String str4, String str5, String str6, Long l2, Long l3, Long l4, mr0 mr0Var, or0 or0Var) {
        mr0Var.getClass();
        or0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = l2;
        this.i = l3;
        this.j = l4;
        this.k = mr0Var;
        this.l = or0Var;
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
            u.C(str, "activity type", linkedHashMapW);
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "comment", linkedHashMapW);
        }
        u.C(this.d, "conditions", linkedHashMapW);
        String str3 = this.e;
        if (str3 != null) {
            u.C(str3, "original activity type", linkedHashMapW);
        }
        String str4 = this.f;
        if (str4 != null) {
            u.C(str4, "original comment", linkedHashMapW);
        }
        String str5 = this.g;
        if (str5 != null) {
            u.C(str5, "original conditions", linkedHashMapW);
        }
        Long l2 = this.h;
        if (l2 != null) {
            linkedHashMapW.put("original rating", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("rating", new jz0(this.i.longValue()));
        Long l3 = this.j;
        if (l3 != null) {
            linkedHashMapW.put("review id", new jz0(l3.longValue()));
        }
        linkedHashMapW.put("update source", new sz0(this.k.getAnalyticsValue()));
        linkedHashMapW.put("variant", new sz0(this.l.getAnalyticsValue()));
        gb0Var.b("review updated", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewUpdated : ", sjk.e(new Pair("activity_id", this.a), new Pair("activity_type", this.b), new Pair("comment", this.c), new Pair("conditions", this.d), new Pair("original_activity_type", this.e), new Pair("original_comment", this.f), new Pair("original_conditions", this.g), new Pair("original_rating", this.h), new Pair("rating", this.i), new Pair("review_id", this.j), new Pair("update_source", this.k), new Pair("variant", this.l)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqt)) {
            return false;
        }
        zqt zqtVar = (zqt) obj;
        return Intrinsics.f(this.a, zqtVar.a) && Intrinsics.f(this.b, zqtVar.b) && Intrinsics.f(this.c, zqtVar.c) && this.d.equals(zqtVar.d) && Intrinsics.f(this.e, zqtVar.e) && Intrinsics.f(this.f, zqtVar.f) && Intrinsics.f(this.g, zqtVar.g) && Intrinsics.f(this.h, zqtVar.h) && this.i.equals(zqtVar.i) && Intrinsics.f(this.j, zqtVar.j) && this.k == zqtVar.k && this.l == zqtVar.l;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iA = fbu.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.d);
        String str3 = this.e;
        int iHashCode3 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.h;
        int iE = coi.e(this.i, (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31, 31);
        Long l3 = this.j;
        return this.l.hashCode() + ((this.k.hashCode() + ((iE + (l3 != null ? l3.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ReviewUpdatedEvent(activity_id=", this.a, ", activity_type=", this.b, ", comment=");
        rr4.B(sbG, this.c, ", conditions=", this.d, ", original_activity_type=");
        rr4.B(sbG, this.e, ", original_comment=", this.f, ", original_conditions=");
        sbG.append(this.g);
        sbG.append(", original_rating=");
        sbG.append(this.h);
        sbG.append(", rating=");
        coi.t(sbG, this.i, ", review_id=", this.j, ", update_source=");
        sbG.append(this.k);
        sbG.append(", variant=");
        sbG.append(this.l);
        sbG.append(")");
        return sbG.toString();
    }
}
