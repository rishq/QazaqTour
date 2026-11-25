package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dsd implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;

    public dsd(String str, Long l, String str2, String str3, String str4, Long l2) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = l2;
        this.f = str4;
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
            linkedHashMapW.put("item index", new jz0(l.longValue()));
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "item slug", linkedHashMapW);
        }
        String str3 = this.d;
        if (str3 != null) {
            u.C(str3, "item type", linkedHashMapW);
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("section index", new jz0(l2.longValue()));
        }
        String str4 = this.f;
        if (str4 != null) {
            u.C(str4, "section type", linkedHashMapW);
        }
        gb0Var.b("for you page item clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ForYouPageItemClicked : ", sjk.e(new Pair("detailed_section_type", this.a), new Pair("item_index", this.b), new Pair("item_slug", this.c), new Pair("item_type", this.d), new Pair("section_index", this.e), new Pair("section_type", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dsd)) {
            return false;
        }
        dsd dsdVar = (dsd) obj;
        return Intrinsics.f(this.a, dsdVar.a) && Intrinsics.f(this.b, dsdVar.b) && Intrinsics.f(this.c, dsdVar.c) && Intrinsics.f(this.d, dsdVar.d) && Intrinsics.f(this.e, dsdVar.e) && Intrinsics.f(this.f, dsdVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ForYouPageItemClickedEvent(detailed_section_type=", this.a, ", item_index=", this.b, ", item_slug=");
        rr4.B(sbH, this.c, ", item_type=", this.d, ", section_index=");
        sbH.append(this.e);
        sbH.append(", section_type=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
