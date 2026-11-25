package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class esd implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final String c;
    public final List d;
    public final Long e;
    public final String f;

    public esd(String str, Long l, String str2, List list, Long l2, String str3) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = list;
        this.e = l2;
        this.f = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "detailed section type", linkedHashMapW);
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("item count", new jz0(l.longValue()));
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "item slug", linkedHashMapW);
        }
        List list = this.d;
        if (list != null) {
            linkedHashMapW.put("item types", new ez0(list));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("section index", new jz0(l2.longValue()));
        }
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "section type", linkedHashMapW);
        }
        gb0Var.b("for you page section dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ForYouPageSectionDismissed : ", sjk.e(new Pair("detailed_section_type", this.a), new Pair("item_count", this.b), new Pair("item_slug", this.c), new Pair("item_types", this.d), new Pair("section_index", this.e), new Pair("section_type", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esd)) {
            return false;
        }
        esd esdVar = (esd) obj;
        return Intrinsics.f(this.a, esdVar.a) && Intrinsics.f(this.b, esdVar.b) && Intrinsics.f(this.c, esdVar.c) && Intrinsics.f(this.d, esdVar.d) && Intrinsics.f(this.e, esdVar.e) && Intrinsics.f(this.f, esdVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ForYouPageSectionDismissedEvent(detailed_section_type=", this.a, ", item_count=", this.b, ", item_slug=");
        yjx.w(sbH, this.c, ", item_types=", this.d, ", section_index=");
        sbH.append(this.e);
        sbH.append(", section_type=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
