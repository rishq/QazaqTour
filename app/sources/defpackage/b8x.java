package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b8x implements sy0, xa0 {
    public final wg0 a;
    public final Boolean b;
    public final String c;
    public final qt0 d;

    public b8x(wg0 wg0Var, Boolean bool, String str, qt0 qt0Var) {
        this.a = wg0Var;
        this.b = bool;
        this.c = str;
        this.d = qt0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        wg0 wg0Var = this.a;
        if (wg0Var != null) {
            linkedHashMapW.put("date filtered", new sz0(wg0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.b.booleanValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        qt0 qt0Var = this.d;
        if (qt0Var != null) {
            linkedHashMapW.put("slider method", new sz0(qt0Var.getAnalyticsValue()));
        }
        gb0Var.b("stats date slider tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("StatsDateSliderTapped : ", sjk.e(new Pair("date_filtered", this.a), new Pair("owned_by_user", this.b), new Pair("owner_id", this.c), new Pair("slider_method", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8x)) {
            return false;
        }
        b8x b8xVar = (b8x) obj;
        return this.a == b8xVar.a && this.b.equals(b8xVar.b) && Intrinsics.f(this.c, b8xVar.c) && this.d == b8xVar.d;
    }

    public final int hashCode() {
        wg0 wg0Var = this.a;
        int iC = cy3.c(this.b, (wg0Var == null ? 0 : wg0Var.hashCode()) * 31, 31);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        qt0 qt0Var = this.d;
        return iHashCode + (qt0Var != null ? qt0Var.hashCode() : 0);
    }

    public final String toString() {
        return "StatsDateSliderTappedEvent(date_filtered=" + this.a + ", owned_by_user=" + this.b + ", owner_id=" + this.c + ", slider_method=" + this.d + ")";
    }
}
