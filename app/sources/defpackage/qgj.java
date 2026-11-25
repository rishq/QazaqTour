package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qgj implements sy0, xa0 {
    public final yk0 a;

    public qgj(yk0 yk0Var) {
        this.a = yk0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        yk0 yk0Var = this.a;
        if (yk0Var != null) {
            linkedHashMapW.put("log out reason", new sz0(yk0Var.getAnalyticsValue()));
        }
        gb0Var.b("logged out", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LoggedOut : ", rjk.b(new Pair("log_out_reason", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qgj) && this.a == ((qgj) obj).a;
    }

    public final int hashCode() {
        yk0 yk0Var = this.a;
        if (yk0Var == null) {
            return 0;
        }
        return yk0Var.hashCode();
    }

    public final String toString() {
        return "LoggedOutEvent(log_out_reason=" + this.a + ")";
    }
}
