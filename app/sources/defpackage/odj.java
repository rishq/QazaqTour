package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class odj implements sy0, xa0 {
    public final od0 a;
    public final cp0 b;

    public odj(od0 od0Var, cp0 cp0Var) {
        od0Var.getClass();
        this.a = od0Var;
        this.b = cp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("login type", new sz0(this.a.getAnalyticsValue()));
        cp0 cp0Var = this.b;
        if (cp0Var != null) {
            linkedHashMapW.put("persistent auth", new sz0(cp0Var.getAnalyticsValue()));
        }
        gb0Var.b("log in succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LogInSuccess : ", sjk.e(new Pair("authentication_type", this.a), new Pair("deferred_deep_link_type", null), new Pair("persistent_auth", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof odj)) {
            return false;
        }
        odj odjVar = (odj) obj;
        return this.a == odjVar.a && this.b == odjVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        cp0 cp0Var = this.b;
        return iHashCode + (cp0Var == null ? 0 : cp0Var.hashCode());
    }

    public final String toString() {
        return "LogInSuccessEvent(authentication_type=" + this.a + ", deferred_deep_link_type=null, persistent_auth=" + this.b + ")";
    }
}
