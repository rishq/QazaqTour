package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aup implements sy0, xa0 {
    public final ap0 a;

    public aup(ap0 ap0Var) {
        this.a = ap0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ap0 ap0Var = this.a;
        if (ap0Var != null) {
            linkedHashMapW.put("payment selection", new sz0(ap0Var.getAnalyticsValue()));
        }
        gb0Var.b("payment selection method tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PaymentSelectionMethodTapped : ", rjk.b(new Pair("payment_selection", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aup) && this.a == ((aup) obj).a;
    }

    public final int hashCode() {
        ap0 ap0Var = this.a;
        if (ap0Var == null) {
            return 0;
        }
        return ap0Var.hashCode();
    }

    public final String toString() {
        return "PaymentSelectionMethodTappedEvent(payment_selection=" + this.a + ")";
    }
}
