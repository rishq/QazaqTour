package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fsd implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final Long c;
    public final String d;
    public final List e;
    public final Long f;
    public final String g;

    public fsd(String str, Long l, Long l2, String str2, List list, Long l3, String str3) {
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = str2;
        this.e = list;
        this.f = l3;
        this.g = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "detailed section type", linkedHashMapW);
        }
        linkedHashMapW.put("dwell time seconds", new jz0(this.b.longValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("item count", new jz0(l.longValue()));
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "item slug", linkedHashMapW);
        }
        List list = this.e;
        if (list != null) {
            linkedHashMapW.put("item types", new ez0(list));
        }
        Long l2 = this.f;
        if (l2 != null) {
            linkedHashMapW.put("section index", new jz0(l2.longValue()));
        }
        String str3 = this.g;
        if (str3 != null) {
            u.C(str3, "section type", linkedHashMapW);
        }
        gb0Var.b("for you page section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ForYouPageSectionViewed : ", sjk.e(new Pair("detailed_section_type", this.a), new Pair("dwell_time_seconds", this.b), new Pair("item_count", this.c), new Pair("item_slug", this.d), new Pair("item_types", this.e), new Pair("section_index", this.f), new Pair("section_type", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fsd)) {
            return false;
        }
        fsd fsdVar = (fsd) obj;
        return Intrinsics.f(this.a, fsdVar.a) && this.b.equals(fsdVar.b) && Intrinsics.f(this.c, fsdVar.c) && Intrinsics.f(this.d, fsdVar.d) && Intrinsics.f(this.e, fsdVar.e) && Intrinsics.f(this.f, fsdVar.f) && Intrinsics.f(this.g, fsdVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iE = coi.e(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        Long l = this.c;
        int iHashCode = (iE + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.e;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ForYouPageSectionViewedEvent(detailed_section_type=", this.a, ", dwell_time_seconds=", this.b, ", item_count=");
        h18.s(sbH, this.c, ", item_slug=", this.d, ", item_types=");
        sbH.append(this.e);
        sbH.append(", section_index=");
        sbH.append(this.f);
        sbH.append(", section_type=");
        return u.p(sbH, this.g, ")");
    }
}
