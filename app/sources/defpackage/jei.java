package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jei implements sy0, xa0 {
    public final String a;
    public final ck0 b;
    public final long c;
    public final ik0 d;
    public final am0 e;
    public final String f;

    public jei(String str, ck0 ck0Var, long j, ik0 ik0Var, am0 am0Var, String str2) {
        ck0Var.getClass();
        ik0Var.getClass();
        this.a = str;
        this.b = ck0Var;
        this.c = j;
        this.d = ik0Var;
        this.e = am0Var;
        this.f = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        linkedHashMapW.put("list creation screen", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("list id", new jz0(this.c));
        linkedHashMapW.put("list type", new sz0(this.d.getAnalyticsValue()));
        am0 am0Var = this.e;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "page slug", linkedHashMapW);
        }
        gb0Var.b("list added", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListAdded : ", sjk.e(new Pair("inspirational_list_type", this.a), new Pair("list_creation_screen", this.b), new Pair("list_id", Long.valueOf(this.c)), new Pair("list_type", this.d), new Pair("navigated_from", this.e), new Pair("page_slug", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jei)) {
            return false;
        }
        jei jeiVar = (jei) obj;
        return Intrinsics.f(this.a, jeiVar.a) && this.b == jeiVar.b && this.c == jeiVar.c && this.d == jeiVar.d && this.e == jeiVar.e && Intrinsics.f(this.f, jeiVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.d.hashCode() + u.b((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.c)) * 31;
        am0 am0Var = this.e;
        int iHashCode2 = (iHashCode + (am0Var == null ? 0 : am0Var.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "ListAddedEvent(inspirational_list_type=" + this.a + ", list_creation_screen=" + this.b + ", list_id=" + this.c + ", list_type=" + this.d + ", navigated_from=" + this.e + ", page_slug=" + this.f + ")";
    }
}
