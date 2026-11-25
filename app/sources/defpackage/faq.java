package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class faq implements sy0, xa0 {
    public final am0 a;
    public final String b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;

    public faq(am0 am0Var, String str, Long l, Long l2, Long l3, Long l4) {
        this.a = am0Var;
        this.b = str;
        this.c = l;
        this.d = l2;
        this.e = l3;
        this.f = l4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        am0 am0Var = this.a;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "page slug", linkedHashMapW);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("photo count", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail count", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("viewed photo count", new jz0(this.e.longValue()));
        linkedHashMapW.put("viewed trail count", new jz0(this.f.longValue()));
        gb0Var.b("photo story closed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PhotoStoryClosed : ", sjk.e(new Pair("navigated_from", this.a), new Pair("page_slug", this.b), new Pair("photo_count", this.c), new Pair("trail_count", this.d), new Pair("viewed_photo_count", this.e), new Pair("viewed_trail_count", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof faq)) {
            return false;
        }
        faq faqVar = (faq) obj;
        return this.a == faqVar.a && Intrinsics.f(this.b, faqVar.b) && Intrinsics.f(this.c, faqVar.c) && Intrinsics.f(this.d, faqVar.d) && this.e.equals(faqVar.e) && this.f.equals(faqVar.f);
    }

    public final int hashCode() {
        am0 am0Var = this.a;
        int iHashCode = (am0Var == null ? 0 : am0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        return this.f.hashCode() + coi.e(this.e, (iHashCode3 + (l2 != null ? l2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoStoryClosedEvent(navigated_from=");
        sb.append(this.a);
        sb.append(", page_slug=");
        sb.append(this.b);
        sb.append(", photo_count=");
        coi.t(sb, this.c, ", trail_count=", this.d, ", viewed_photo_count=");
        sb.append(this.e);
        sb.append(", viewed_trail_count=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
