package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class asg implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public asg(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("button location", new jz0(1L));
        u.C(this.a, "button text", linkedHashMapW);
        u.C(this.b, "external link url", linkedHashMapW);
        String str = this.c;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        u.C(this.d, "page slug", linkedHashMapW);
        u.C(this.e, "page title", linkedHashMapW);
        gb0Var.b("inspirational list external clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListExternalClicked : ", sjk.e(new Pair("button_location", 1L), new Pair("button_text", this.a), new Pair("external_link_url", this.b), new Pair("inspirational_list_type", this.c), new Pair("page_slug", this.d), new Pair("page_title", this.e)));
    }

    public final boolean equals(Object obj) {
        Object obj2 = 1L;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof asg)) {
            return false;
        }
        asg asgVar = (asg) obj;
        return obj2.equals(obj2) && this.a.equals(asgVar.a) && this.b.equals(asgVar.b) && Intrinsics.f(this.c, asgVar.c) && this.d.equals(asgVar.d) && this.e.equals(asgVar.e);
    }

    public final int hashCode() {
        Long l = 1L;
        int iA = fbu.a(fbu.a(l.hashCode() * 31, 31, this.a), 31, this.b);
        String str = this.c;
        return this.e.hashCode() + fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("InspirationalListExternalClickedEvent(button_location=", 1L, ", button_text=", this.a, ", external_link_url=");
        rr4.B(sbG, this.b, ", inspirational_list_type=", this.c, ", page_slug=");
        return rr4.r(sbG, this.d, ", page_title=", this.e, ")");
    }
}
