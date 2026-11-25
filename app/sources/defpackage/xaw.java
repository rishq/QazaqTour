package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xaw implements sy0, xa0 {
    public final od0 a;
    public final String b;

    public xaw(od0 od0Var, String str) {
        od0Var.getClass();
        this.a = od0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("signup type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("failure type", new sz0(this.b));
        gb0Var.b("sign up failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpFailed : ", sjk.e(new Pair("authentication_type", this.a), new Pair("failure_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xaw)) {
            return false;
        }
        xaw xawVar = (xaw) obj;
        return this.a == xawVar.a && this.b.equals(xawVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SignUpFailedEvent(authentication_type=" + this.a + ", failure_type=" + this.b + ")";
    }
}
