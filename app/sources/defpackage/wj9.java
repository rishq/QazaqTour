package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wj9 implements sy0, xa0 {
    public final es0 a;

    public wj9(es0 es0Var) {
        this.a = es0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        es0 es0Var = this.a;
        if (es0Var != null) {
            linkedHashMapW.put("search origin", new sz0(es0Var.getAnalyticsValue()));
        }
        gb0Var.b("distance away slider tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DistanceAwaySliderTapped : ", rjk.b(new Pair("search_origin", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wj9) && this.a == ((wj9) obj).a;
    }

    public final int hashCode() {
        es0 es0Var = this.a;
        if (es0Var == null) {
            return 0;
        }
        return es0Var.hashCode();
    }

    public final String toString() {
        return "DistanceAwaySliderTappedEvent(search_origin=" + this.a + ")";
    }
}
