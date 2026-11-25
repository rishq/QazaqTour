package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k9y implements sy0, xa0 {
    public final kl0 a;

    public k9y(kl0 kl0Var) {
        this.a = kl0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        gb0Var.b("take me there distance threshold exceeded prompt shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TakeMeThereDistanceThresholdExceededPromptShown : ", rjk.b(new Pair("map_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k9y) && this.a == ((k9y) obj).a;
    }

    public final int hashCode() {
        kl0 kl0Var = this.a;
        if (kl0Var == null) {
            return 0;
        }
        return kl0Var.hashCode();
    }

    public final String toString() {
        return "TakeMeThereDistanceThresholdExceededPromptShownEvent(map_location=" + this.a + ")";
    }
}
