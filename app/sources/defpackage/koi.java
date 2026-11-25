package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class koi implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final ak0 c;
    public final boolean d;
    public final String e;

    public koi(Long l, String str, ak0 ak0Var, boolean z, String str2) {
        ak0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = ak0Var;
        this.d = z;
        this.e = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("item count", new jz0(this.a.longValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "list id", linkedHashMapW);
        }
        linkedHashMapW.put("list type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.d));
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        gb0Var.b("list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListViewed : ", sjk.e(new Pair("from", null), new Pair("item_count", this.a), new Pair("list_id", this.b), new Pair("list_type", this.c), new Pair("owned_by_user", Boolean.valueOf(this.d)), new Pair("owner_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof koi)) {
            return false;
        }
        koi koiVar = (koi) obj;
        return this.a.equals(koiVar.a) && Intrinsics.f(this.b, koiVar.b) && this.c == koiVar.c && this.d == koiVar.d && Intrinsics.f(this.e, koiVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = jg3.b((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.d);
        String str2 = this.e;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ListViewedEvent(from=null, item_count=", this.a, ", list_id=", this.b, ", list_type=");
        sbG.append(this.c);
        sbG.append(", owned_by_user=");
        sbG.append(this.d);
        sbG.append(", owner_id=");
        return u.p(sbG, this.e, ")");
    }
}
