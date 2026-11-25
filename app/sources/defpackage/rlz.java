package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rlz implements sy0, xa0 {
    public final String a;
    public final aw0 b;
    public final yv0 c;

    public rlz(String str, aw0 aw0Var, yv0 yv0Var) {
        this.a = str;
        this.b = aw0Var;
        this.c = yv0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        aw0 aw0Var = this.b;
        if (aw0Var != null) {
            linkedHashMapW.put("trail page action", new sz0(aw0Var.getAnalyticsValue()));
        }
        yv0 yv0Var = this.c;
        if (yv0Var != null) {
            linkedHashMapW.put("trail page location", new sz0(yv0Var.getAnalyticsValue()));
        }
        gb0Var.b("trail details action tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsActionTapped : ", sjk.e(new Pair("trail_id", this.a), new Pair("trail_page_action", this.b), new Pair("trail_page_location", this.c), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rlz)) {
            return false;
        }
        rlz rlzVar = (rlz) obj;
        return Intrinsics.f(this.a, rlzVar.a) && this.b == rlzVar.b && this.c == rlzVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        aw0 aw0Var = this.b;
        int iHashCode2 = (iHashCode + (aw0Var == null ? 0 : aw0Var.hashCode())) * 31;
        yv0 yv0Var = this.c;
        return (iHashCode2 + (yv0Var != null ? yv0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "TrailDetailsActionTappedEvent(trail_id=" + this.a + ", trail_page_action=" + this.b + ", trail_page_location=" + this.c + ", trail_page_type=null)";
    }
}
