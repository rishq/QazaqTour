package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfi implements sy0, xa0 {
    public final gk0 a;
    public final Long b;
    public final String c;
    public final ak0 d;
    public final Boolean e;
    public final String f;

    public lfi(gk0 gk0Var, Long l, String str, ak0 ak0Var, Boolean bool, String str2) {
        gk0Var.getClass();
        ak0Var.getClass();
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
        linkedHashMapW.put("entry point", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("item count", new jz0(this.b.longValue()));
        linkedHashMapW.put("list id", new sz0(this.c));
        linkedHashMapW.put("list type", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.e.booleanValue()));
        String str = this.f;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("list deleted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListDeleted : ", sjk.e(new Pair("entry_point", this.a), new Pair("item_count", this.b), new Pair("list_id", this.c), new Pair("list_type", this.d), new Pair("owned_by_user", this.e), new Pair("owner_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfi)) {
            return false;
        }
        lfi lfiVar = (lfi) obj;
        return this.a == lfiVar.a && this.b.equals(lfiVar.b) && this.c.equals(lfiVar.c) && this.d == lfiVar.d && this.e.equals(lfiVar.e) && Intrinsics.f(this.f, lfiVar.f);
    }

    public final int hashCode() {
        int iC = cy3.c(this.e, (this.d.hashCode() + fbu.a(coi.e(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31, 31);
        String str = this.f;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ListDeletedEvent(entry_point=" + this.a + ", item_count=" + this.b + ", list_id=" + this.c + ", list_type=" + this.d + ", owned_by_user=" + this.e + ", owner_id=" + this.f + ")";
    }
}
