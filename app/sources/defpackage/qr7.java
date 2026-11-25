package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qr7 implements sy0, xa0 {
    public final qg0 a;

    public qr7(qg0 qg0Var) {
        qg0Var.getClass();
        this.a = qg0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("custom route mode", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("custom route mode selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteModeSelected : ", rjk.b(new Pair("custom_route_mode", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qr7) && this.a == ((qr7) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CustomRouteModeSelectedEvent(custom_route_mode=" + this.a + ")";
    }
}
