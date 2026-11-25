package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fvv implements sy0, xa0 {
    public final gi0 a;

    public fvv(gi0 gi0Var) {
        gi0Var.getClass();
        this.a = gi0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("facebook login action", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("settings facebook login configured", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SettingsFacebookLoginConfigured : ", rjk.b(new Pair("facebook_login_action", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fvv) && this.a == ((fvv) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SettingsFacebookLoginConfiguredEvent(facebook_login_action=" + this.a + ")";
    }
}
