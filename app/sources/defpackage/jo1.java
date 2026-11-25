package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jo1 implements sy0, xa0 {
    public final wd0 a;
    public final double b;

    public jo1(wd0 wd0Var, double d) {
        this.a = wd0Var;
        this.b = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        wd0 wd0Var = this.a;
        if (wd0Var != null) {
            linkedHashMapW.put("tab name", new sz0(wd0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("total display time", new wc0(this.b));
        gb0Var.b("app exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AppExited : ", sjk.e(new Pair("tab_name", this.a), new Pair("total_display_time", Double.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo1)) {
            return false;
        }
        jo1 jo1Var = (jo1) obj;
        return this.a == jo1Var.a && Double.compare(this.b, jo1Var.b) == 0;
    }

    public final int hashCode() {
        wd0 wd0Var = this.a;
        return Double.hashCode(this.b) + ((wd0Var == null ? 0 : wd0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "AppExitedEvent(tab_name=" + this.a + ", total_display_time=" + this.b + ")";
    }
}
