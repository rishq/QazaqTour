package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ata implements sy0, xa0 {
    public final sh0 a;

    public ata(sh0 sh0Var) {
        sh0Var.getClass();
        this.a = sh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("error type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("error alert viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ErrorAlertViewed : ", rjk.b(new Pair("error_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ata) && this.a == ((ata) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ErrorAlertViewedEvent(error_type=" + this.a + ")";
    }
}
