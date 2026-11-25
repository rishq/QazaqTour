package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kon implements sy0, xa0 {
    public final Boolean a;

    public kon(Boolean bool) {
        this.a = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("free scan available", new gc0(this.a.booleanValue()));
        gb0Var.b("observation id upsell cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDUpsellCTAClicked : ", rjk.b(new Pair("free_scan_available", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kon) && this.a.equals(((kon) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ObservationIDUpsellCTAClickedEvent(free_scan_available=" + this.a + ")";
    }
}
