package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g7x implements sy0, xa0 {
    public final String a;
    public final mt0 b;
    public final Boolean c;
    public final String d;

    public g7x(String str, mt0 mt0Var, Boolean bool, String str2) {
        this.a = str;
        this.b = mt0Var;
        this.c = bool;
        this.d = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "achievement", linkedHashMapW);
        }
        mt0 mt0Var = this.b;
        if (mt0Var != null) {
            linkedHashMapW.put("carousel type", new sz0(mt0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.c.booleanValue()));
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        gb0Var.b("stats activity drawer shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("StatsActivityDrawerShown : ", sjk.e(new Pair("achievement", this.a), new Pair("carousel_type", this.b), new Pair("highlight", null), new Pair("owned_by_user", this.c), new Pair("owner_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7x)) {
            return false;
        }
        g7x g7xVar = (g7x) obj;
        return Intrinsics.f(this.a, g7xVar.a) && this.b == g7xVar.b && this.c.equals(g7xVar.c) && Intrinsics.f(this.d, g7xVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        mt0 mt0Var = this.b;
        int iC = cy3.c(this.c, (iHashCode + (mt0Var == null ? 0 : mt0Var.hashCode())) * 961, 31);
        String str2 = this.d;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "StatsActivityDrawerShownEvent(achievement=" + this.a + ", carousel_type=" + this.b + ", highlight=null, owned_by_user=" + this.c + ", owner_id=" + this.d + ")";
    }
}
