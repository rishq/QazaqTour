package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p3z implements sy0, xa0 {
    public final kv0 a;
    public final iv0 b;
    public final mv0 c;

    public p3z(kv0 kv0Var, iv0 iv0Var, mv0 mv0Var) {
        kv0Var.getClass();
        iv0Var.getClass();
        mv0Var.getClass();
        this.a = kv0Var;
        this.b = iv0Var;
        this.c = mv0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put(ggz.FEATURE, new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("tooltip action", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("tooltip location", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("tooltip action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TooltipActionTaken : ", sjk.e(new Pair(ggz.FEATURE, this.a), new Pair("tooltip_action", this.b), new Pair("tooltip_location", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3z)) {
            return false;
        }
        p3z p3zVar = (p3z) obj;
        return this.a == p3zVar.a && this.b == p3zVar.b && this.c == p3zVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TooltipActionTakenEvent(feature=" + this.a + ", tooltip_action=" + this.b + ", tooltip_location=" + this.c + ")";
    }
}
