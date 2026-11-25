package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iyv implements sy0, xa0 {
    public final uj0 a;

    public iyv(uj0 uj0Var, int i) {
        this.a = (i & 1) != 0 ? null : uj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        uj0 uj0Var = this.a;
        if (uj0Var != null) {
            linkedHashMapW.put("location", new sz0(uj0Var.getAnalyticsValue()));
        }
        gb0Var.b("share canceled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareCanceled : ", sjk.e(new Pair("location", this.a), new Pair("raw_channel", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iyv) && this.a == ((iyv) obj).a;
    }

    public final int hashCode() {
        uj0 uj0Var = this.a;
        return (uj0Var == null ? 0 : uj0Var.hashCode()) * 31;
    }

    public final String toString() {
        return "ShareCanceledEvent(location=" + this.a + ", raw_channel=null)";
    }
}
