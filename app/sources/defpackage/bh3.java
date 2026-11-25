package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bh3 implements sy0, xa0 {
    public final wd0 a;
    public final wd0 b;
    public final double c;

    public bh3(wd0 wd0Var, wd0 wd0Var2, double d) {
        wd0Var.getClass();
        wd0Var2.getClass();
        this.a = wd0Var;
        this.b = wd0Var2;
        this.c = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("from tab", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("to tab", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("total display time", new wc0(this.c));
        gb0Var.b("bottom nav tab switched", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BottomNavTabSwitched : ", sjk.e(new Pair("from_tab", this.a), new Pair("to_tab", this.b), new Pair("total_display_time", Double.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh3)) {
            return false;
        }
        bh3 bh3Var = (bh3) obj;
        return this.a == bh3Var.a && this.b == bh3Var.b && Double.compare(this.c, bh3Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomNavTabSwitchedEvent(from_tab=");
        sb.append(this.a);
        sb.append(", to_tab=");
        sb.append(this.b);
        sb.append(", total_display_time=");
        return d6e.f(this.c, ")", sb);
    }
}
