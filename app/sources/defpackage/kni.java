package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kni implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final ak0 c;
    public final Boolean d;
    public final String e;
    public final kk0 f;
    public final kk0 g;

    public kni(Long l, String str, ak0 ak0Var, Boolean bool, String str2, kk0 kk0Var, kk0 kk0Var2) {
        this.a = l;
        this.b = str;
        this.c = ak0Var;
        this.d = bool;
        this.e = str2;
        this.f = kk0Var;
        this.g = kk0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("item count", new jz0(this.a.longValue()));
        u.C(this.b, "list id", linkedHashMapW);
        ak0 ak0Var = this.c;
        if (ak0Var != null) {
            linkedHashMapW.put("list type", new sz0(ak0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.d.booleanValue()));
        String str = this.e;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        kk0 kk0Var = this.f;
        if (kk0Var != null) {
            linkedHashMapW.put("previous sort method", new sz0(kk0Var.getAnalyticsValue()));
        }
        kk0 kk0Var2 = this.g;
        if (kk0Var2 != null) {
            linkedHashMapW.put("sort method selected", new sz0(kk0Var2.getAnalyticsValue()));
        }
        gb0Var.b("list sort changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListSortChanged : ", sjk.e(new Pair("item_count", this.a), new Pair("list_id", this.b), new Pair("list_type", this.c), new Pair("owned_by_user", this.d), new Pair("owner_id", this.e), new Pair("previous_sort_method", this.f), new Pair("sort_method_selected", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kni)) {
            return false;
        }
        kni kniVar = (kni) obj;
        return this.a.equals(kniVar.a) && this.b.equals(kniVar.b) && this.c == kniVar.c && this.d.equals(kniVar.d) && Intrinsics.f(this.e, kniVar.e) && this.f == kniVar.f && this.g == kniVar.g;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        ak0 ak0Var = this.c;
        int iC = cy3.c(this.d, (iA + (ak0Var == null ? 0 : ak0Var.hashCode())) * 31, 31);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        kk0 kk0Var = this.f;
        int iHashCode2 = (iHashCode + (kk0Var == null ? 0 : kk0Var.hashCode())) * 31;
        kk0 kk0Var2 = this.g;
        return iHashCode2 + (kk0Var2 != null ? kk0Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ListSortChangedEvent(item_count=", this.a, ", list_id=", this.b, ", list_type=");
        sbG.append(this.c);
        sbG.append(", owned_by_user=");
        sbG.append(this.d);
        sbG.append(", owner_id=");
        sbG.append(this.e);
        sbG.append(", previous_sort_method=");
        sbG.append(this.f);
        sbG.append(", sort_method_selected=");
        sbG.append(this.g);
        sbG.append(")");
        return sbG.toString();
    }
}
