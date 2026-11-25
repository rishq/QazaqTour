package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ndj implements sy0, xa0 {
    public final od0 a;
    public final String b;
    public final cp0 c;

    public ndj(od0 od0Var, String str, cp0 cp0Var) {
        od0Var.getClass();
        this.a = od0Var;
        this.b = str;
        this.c = cp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("login type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("failure type", new sz0(this.b));
        cp0 cp0Var = this.c;
        if (cp0Var != null) {
            linkedHashMapW.put("persistent auth", new sz0(cp0Var.getAnalyticsValue()));
        }
        gb0Var.b("log in failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LogInFailed : ", sjk.e(new Pair("authentication_type", this.a), new Pair("failure_type", this.b), new Pair("persistent_auth", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndj)) {
            return false;
        }
        ndj ndjVar = (ndj) obj;
        return this.a == ndjVar.a && this.b.equals(ndjVar.b) && this.c == ndjVar.c;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        cp0 cp0Var = this.c;
        return iA + (cp0Var == null ? 0 : cp0Var.hashCode());
    }

    public final String toString() {
        return "LogInFailedEvent(authentication_type=" + this.a + ", failure_type=" + this.b + ", persistent_auth=" + this.c + ")";
    }
}
