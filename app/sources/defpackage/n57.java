package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n57 implements sy0, xa0 {
    public final ArrayList a;

    public n57(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("alert text type", new ez0(this.a));
        gb0Var.b("custom route builder alert viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteBuilderAlertViewed : ", rjk.b(new Pair("alert_text_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n57) && this.a.equals(((n57) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.j("CustomRouteBuilderAlertViewedEvent(alert_text_type=", ")", this.a);
    }
}
