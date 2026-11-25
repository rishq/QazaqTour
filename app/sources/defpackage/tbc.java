package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tbc implements sy0, xa0 {
    public final wp0 a;

    public tbc(wp0 wp0Var) {
        wp0Var.getClass();
        this.a = wp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put(ggz.FEATURE, new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("feature access preview started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FeatureAccessPreviewStarted : ", rjk.b(new Pair(ggz.FEATURE, this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tbc) && this.a == ((tbc) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FeatureAccessPreviewStartedEvent(feature=" + this.a + ")";
    }
}
