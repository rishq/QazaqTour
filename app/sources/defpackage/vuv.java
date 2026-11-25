package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vuv implements sy0, xa0 {
    public final qs0 a;

    public vuv(qs0 qs0Var) {
        qs0Var.getClass();
        this.a = qs0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("settings action", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SettingsAction : ", sjk.e(new Pair("action_location", null), new Pair("action_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vuv) && this.a == ((vuv) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SettingsActionEvent(action_location=null, action_type=" + this.a + ")";
    }
}
