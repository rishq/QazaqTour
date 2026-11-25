package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hyv implements sy0, xa0 {
    public final ys0 a;

    public hyv(ys0 ys0Var) {
        this.a = ys0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ys0 ys0Var = this.a;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        gb0Var.b("share auto close", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareAutoClose : ", rjk.b(new Pair("source", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hyv) && this.a == ((hyv) obj).a;
    }

    public final int hashCode() {
        ys0 ys0Var = this.a;
        if (ys0Var == null) {
            return 0;
        }
        return ys0Var.hashCode();
    }

    public final String toString() {
        return "ShareAutoCloseEvent(source=" + this.a + ")";
    }
}
