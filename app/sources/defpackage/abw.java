package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class abw implements sy0, xa0 {
    public final et0 a;

    public abw(et0 et0Var) {
        et0Var.getClass();
        this.a = et0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("signup forgot password type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("sign up forgot password tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpForgotPasswordTapped : ", rjk.b(new Pair("signup_forgot_password_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof abw) && this.a == ((abw) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SignUpForgotPasswordTappedEvent(signup_forgot_password_type=" + this.a + ")";
    }
}
