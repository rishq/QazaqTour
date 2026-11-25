package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vpd implements sy0, xa0 {
    public final ui0 a;
    public final ui0 b;

    public vpd(ui0 ui0Var, ui0 ui0Var2) {
        ui0Var.getClass();
        ui0Var2.getClass();
        this.a = ui0Var;
        this.b = ui0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("new status", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("old status", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("follower requests setting changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FollowerRequestsSettingChanged : ", sjk.e(new Pair("new_status", this.a), new Pair("old_status", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vpd)) {
            return false;
        }
        vpd vpdVar = (vpd) obj;
        return this.a == vpdVar.a && this.b == vpdVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FollowerRequestsSettingChangedEvent(new_status=" + this.a + ", old_status=" + this.b + ")";
    }
}
