package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bf implements sy0, xa0 {
    public final ae0 a;
    public final String b;
    public final wd0 c;

    public bf(ae0 ae0Var, String str, wd0 wd0Var, int i) {
        wd0Var = (i & 16) != 0 ? null : wd0Var;
        str.getClass();
        this.a = ae0Var;
        this.b = str;
        this.c = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ae0 ae0Var = this.a;
        if (ae0Var != null) {
            linkedHashMapW.put("detailed card location", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map id", new sz0(this.b));
        wd0 wd0Var = this.c;
        if (wd0Var != null) {
            linkedHashMapW.put("tab location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("activity card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityCardClicked : ", sjk.e(new Pair("detailed_card_location", this.a), new Pair("map_id", this.b), new Pair("owned_by_user", null), new Pair("owner_id", null), new Pair("tab_location", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf)) {
            return false;
        }
        bf bfVar = (bf) obj;
        return this.a == bfVar.a && Intrinsics.f(this.b, bfVar.b) && this.c == bfVar.c;
    }

    public final int hashCode() {
        ae0 ae0Var = this.a;
        int iA = fbu.a((ae0Var == null ? 0 : ae0Var.hashCode()) * 31, 29791, this.b);
        wd0 wd0Var = this.c;
        return iA + (wd0Var != null ? wd0Var.hashCode() : 0);
    }

    public final String toString() {
        return "ActivityCardClickedEvent(detailed_card_location=" + this.a + ", map_id=" + this.b + ", owned_by_user=null, owner_id=null, tab_location=" + this.c + ")";
    }
}
