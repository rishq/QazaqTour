package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jmw implements sy0, xa0 {
    public final it0 a;
    public final ArrayList b;

    public jmw(it0 it0Var, ArrayList arrayList) {
        it0Var.getClass();
        this.a = it0Var;
        this.b = arrayList;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("skip reason", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail ids", new ez0(this.b));
        gb0Var.b("smart download skipped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartDownloadSkipped : ", sjk.e(new Pair("network_subtype", null), new Pair("network_type", null), new Pair("skip_reason", this.a), new Pair("trail_ids", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmw)) {
            return false;
        }
        jmw jmwVar = (jmw) obj;
        return this.a == jmwVar.a && this.b.equals(jmwVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SmartDownloadSkippedEvent(network_subtype=null, network_type=null, skip_reason=" + this.a + ", trail_ids=" + this.b + ")";
    }
}
