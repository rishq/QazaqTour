package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ccf implements sy0, xa0 {
    public final String a;
    public final long b;
    public final String c;
    public final Long d;
    public final String e;

    public ccf(long j, Long l, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = l;
        this.e = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("guide id", new sz0(this.a));
        linkedHashMapW.put("section index", new jz0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "section item detail", linkedHashMapW);
        }
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("section item index", new jz0(l.longValue()));
        }
        linkedHashMapW.put("section type", new sz0(this.e));
        gb0Var.b("guide section item viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideSectionItemViewed : ", sjk.e(new Pair("guide_id", this.a), new Pair("section_index", Long.valueOf(this.b)), new Pair("section_item_detail", this.c), new Pair("section_item_index", this.d), new Pair("section_type", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccf)) {
            return false;
        }
        ccf ccfVar = (ccf) obj;
        return Intrinsics.f(this.a, ccfVar.a) && this.b == ccfVar.b && Intrinsics.f(this.c, ccfVar.c) && Intrinsics.f(this.d, ccfVar.d) && Intrinsics.f(this.e, ccfVar.e);
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        return this.e.hashCode() + ((iHashCode + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "GuideSectionItemViewedEvent(guide_id=", this.a, ", section_index=");
        sbT.append(", section_item_detail=");
        sbT.append(this.c);
        sbT.append(", section_item_index=");
        sbT.append(this.d);
        return u.q(sbT, ", section_type=", this.e, ")");
    }

    public /* synthetic */ ccf(String str, long j, String str2) {
        this(j, null, str, null, str2);
    }
}
