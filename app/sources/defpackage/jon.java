package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jon implements sy0, xa0 {
    public final eo0 a;
    public final Boolean b;

    public jon(eo0 eo0Var, Boolean bool) {
        this.a = eo0Var;
        this.b = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        eo0 eo0Var = this.a;
        if (eo0Var != null) {
            linkedHashMapW.put("observation id entry point", new sz0(eo0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("online", new gc0(this.b.booleanValue()));
        gb0Var.b("observation id upload clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDUploadClicked : ", sjk.e(new Pair("observation_id_entry_point", this.a), new Pair("online", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jon)) {
            return false;
        }
        jon jonVar = (jon) obj;
        return this.a == jonVar.a && this.b.equals(jonVar.b);
    }

    public final int hashCode() {
        eo0 eo0Var = this.a;
        return this.b.hashCode() + ((eo0Var == null ? 0 : eo0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ObservationIDUploadClickedEvent(observation_id_entry_point=" + this.a + ", online=" + this.b + ")";
    }
}
