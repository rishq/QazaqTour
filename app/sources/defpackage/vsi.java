package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vsi implements sy0, xa0 {
    public final mk0 a;

    public vsi(mk0 mk0Var) {
        mk0Var.getClass();
        this.a = mk0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("live share cta", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("live share management cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareManagementCTATapped : ", rjk.b(new Pair("live_share_cta", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vsi) && this.a == ((vsi) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LiveShareManagementCTATappedEvent(live_share_cta=" + this.a + ")";
    }
}
