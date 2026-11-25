package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class csg implements sy0, xa0 {
    public final String a;
    public final String b;

    public csg(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        linkedHashMapW.put("page slug", new sz0(this.b));
        gb0Var.b("inspirational list page view error", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListPageViewError : ", sjk.e(new Pair("inspirational_list_type", this.a), new Pair("page_slug", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csg)) {
            return false;
        }
        csg csgVar = (csg) obj;
        return Intrinsics.f(this.a, csgVar.a) && this.b.equals(csgVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return u.k("InspirationalListPageViewErrorEvent(inspirational_list_type=", this.a, ", page_slug=", this.b, ")");
    }
}
