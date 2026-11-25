package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cz9 implements sy0, xa0 {
    public final gk0 a;
    public final Long b;
    public final String c;
    public final ak0 d;
    public final Boolean e;
    public final String f;

    public cz9(gk0 gk0Var, Long l, String str, ak0 ak0Var, Boolean bool, String str2) {
        this.a = gk0Var;
        this.b = l;
        this.c = str;
        this.d = ak0Var;
        this.e = bool;
        this.f = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        gk0 gk0Var = this.a;
        if (gk0Var != null) {
            linkedHashMapW.put("entry point", new sz0(gk0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("item count", new jz0(this.b.longValue()));
        u.C(this.c, "list id", linkedHashMapW);
        ak0 ak0Var = this.d;
        if (ak0Var != null) {
            linkedHashMapW.put("list type", new sz0(ak0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.e.booleanValue()));
        String str = this.f;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("edit list button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EditListButtonTapped : ", sjk.e(new Pair("entry_point", this.a), new Pair("item_count", this.b), new Pair("list_id", this.c), new Pair("list_type", this.d), new Pair("owned_by_user", this.e), new Pair("owner_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz9)) {
            return false;
        }
        cz9 cz9Var = (cz9) obj;
        return this.a == cz9Var.a && this.b.equals(cz9Var.b) && this.c.equals(cz9Var.c) && this.d == cz9Var.d && this.e.equals(cz9Var.e) && Intrinsics.f(this.f, cz9Var.f);
    }

    public final int hashCode() {
        gk0 gk0Var = this.a;
        int iA = fbu.a(coi.e(this.b, (gk0Var == null ? 0 : gk0Var.hashCode()) * 31, 31), 31, this.c);
        ak0 ak0Var = this.d;
        int iC = cy3.c(this.e, (iA + (ak0Var == null ? 0 : ak0Var.hashCode())) * 31, 31);
        String str = this.f;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "EditListButtonTappedEvent(entry_point=" + this.a + ", item_count=" + this.b + ", list_id=" + this.c + ", list_type=" + this.d + ", owned_by_user=" + this.e + ", owner_id=" + this.f + ")";
    }
}
