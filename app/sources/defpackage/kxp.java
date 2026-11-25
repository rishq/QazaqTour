package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kxp implements sy0, xa0 {
    public final iq0 a;
    public final kq0 b;

    public kxp(iq0 iq0Var, kq0 kq0Var) {
        iq0Var.getClass();
        kq0Var.getClass();
        this.a = iq0Var;
        this.b = kq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("prompt trigger", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("prompt type", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("permissions prompt dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PermissionsPromptDismissed : ", sjk.e(new Pair("prompt_trigger", this.a), new Pair("prompt_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kxp)) {
            return false;
        }
        kxp kxpVar = (kxp) obj;
        return this.a == kxpVar.a && this.b == kxpVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PermissionsPromptDismissedEvent(prompt_trigger=" + this.a + ", prompt_type=" + this.b + ")";
    }
}
