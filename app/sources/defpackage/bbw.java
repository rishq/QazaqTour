package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bbw implements sy0, xa0 {
    public final gt0 a;

    public bbw(gt0 gt0Var) {
        this.a = gt0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        gt0 gt0Var = this.a;
        if (gt0Var != null) {
            linkedHashMapW.put("sign up screen continue button type", new sz0(gt0Var.getAnalyticsValue()));
        }
        gb0Var.b("sign up screen continue tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpScreenContinueButtonTapped : ", rjk.b(new Pair("signup_screen_continue_button_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bbw) && this.a == ((bbw) obj).a;
    }

    public final int hashCode() {
        gt0 gt0Var = this.a;
        if (gt0Var == null) {
            return 0;
        }
        return gt0Var.hashCode();
    }

    public final String toString() {
        return "SignUpScreenContinueButtonTappedEvent(signup_screen_continue_button_type=" + this.a + ")";
    }
}
