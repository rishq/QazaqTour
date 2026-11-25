package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yaw implements sy0, xa0 {
    public final ct0 a;

    public yaw(ct0 ct0Var) {
        ct0Var.getClass();
        this.a = ct0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("sign up flow screen name", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("sign up flow back button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpFlowBackButtonTapped : ", rjk.b(new Pair("signup_flow_screen_name", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yaw) && this.a == ((yaw) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SignUpFlowBackButtonTappedEvent(signup_flow_screen_name=" + this.a + ")";
    }
}
