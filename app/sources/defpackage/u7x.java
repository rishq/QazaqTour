package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u7x implements sy0, xa0 {
    public final ot0 a;
    public final Boolean b;
    public final String c;

    public u7x(ot0 ot0Var, Boolean bool, String str) {
        this.a = ot0Var;
        this.b = bool;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ot0 ot0Var = this.a;
        if (ot0Var != null) {
            linkedHashMapW.put("category", new sz0(ot0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.b.booleanValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("stats category selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("StatsCategorySelected : ", sjk.e(new Pair("category", this.a), new Pair("owned_by_user", this.b), new Pair("owner_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7x)) {
            return false;
        }
        u7x u7xVar = (u7x) obj;
        return this.a == u7xVar.a && this.b.equals(u7xVar.b) && Intrinsics.f(this.c, u7xVar.c);
    }

    public final int hashCode() {
        ot0 ot0Var = this.a;
        int iC = cy3.c(this.b, (ot0Var == null ? 0 : ot0Var.hashCode()) * 31, 31);
        String str = this.c;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatsCategorySelectedEvent(category=");
        sb.append(this.a);
        sb.append(", owned_by_user=");
        sb.append(this.b);
        sb.append(", owner_id=");
        return u.p(sb, this.c, ")");
    }
}
