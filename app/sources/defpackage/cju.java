package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cju implements sy0, xa0 {
    public final String a;
    public final ik0 b;
    public final am0 c;
    public final String d;
    public final ur0 e;

    public cju(String str, ik0 ik0Var, am0 am0Var, String str2, ur0 ur0Var) {
        ik0Var.getClass();
        ur0Var.getClass();
        this.a = str;
        this.b = ik0Var;
        this.c = am0Var;
        this.d = str2;
        this.e = ur0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        linkedHashMapW.put("list type", new sz0(this.b.getAnalyticsValue()));
        am0 am0Var = this.c;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("page slug", new sz0(this.d));
        linkedHashMapW.put("save to lists location", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("save to lists tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SaveToListsTapped : ", sjk.e(new Pair("inspirational_list_type", this.a), new Pair("list_type", this.b), new Pair("navigated_from", this.c), new Pair("page_slug", this.d), new Pair("save_to_lists_location", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cju)) {
            return false;
        }
        cju cjuVar = (cju) obj;
        return Intrinsics.f(this.a, cjuVar.a) && this.b == cjuVar.b && this.c == cjuVar.c && this.d.equals(cjuVar.d) && this.e == cjuVar.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        am0 am0Var = this.c;
        return this.e.hashCode() + fbu.a((iHashCode + (am0Var != null ? am0Var.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        return "SaveToListsTappedEvent(inspirational_list_type=" + this.a + ", list_type=" + this.b + ", navigated_from=" + this.c + ", page_slug=" + this.d + ", save_to_lists_location=" + this.e + ")";
    }
}
