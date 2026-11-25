package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jf3 implements sy0, xa0 {
    public final ud0 a;
    public final Long b;

    public jf3(ud0 ud0Var, Long l) {
        this.a = ud0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ud0 ud0Var = this.a;
        if (ud0Var != null) {
            linkedHashMapW.put("action taken", new sz0(ud0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("blue dot mark complete sheet action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BlueDotMarkCompleteSheetActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf3)) {
            return false;
        }
        jf3 jf3Var = (jf3) obj;
        return this.a == jf3Var.a && Intrinsics.f(this.b, jf3Var.b);
    }

    public final int hashCode() {
        ud0 ud0Var = this.a;
        int iHashCode = (ud0Var == null ? 0 : ud0Var.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "BlueDotMarkCompleteSheetActionTakenEvent(action_taken=" + this.a + ", trail_id=" + this.b + ")";
    }
}
