package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fqy implements sy0, xa0 {
    public final ah0 a;
    public final boolean b;

    public fqy(ah0 ah0Var, boolean z) {
        ah0Var.getClass();
        this.a = ah0Var;
        this.b = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("device", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("oauth 2 enabled", new gc0(this.b));
        gb0Var.b("third party connection failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThirdPartyConnectionFailed : ", sjk.e(new Pair("device", this.a), new Pair("oauth_2_enabled", Boolean.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fqy)) {
            return false;
        }
        fqy fqyVar = (fqy) obj;
        return this.a == fqyVar.a && this.b == fqyVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ThirdPartyConnectionFailedEvent(device=" + this.a + ", oauth_2_enabled=" + this.b + ")";
    }
}
