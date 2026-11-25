package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pqy implements sy0, xa0 {
    public final ah0 a;
    public final boolean b;

    public pqy(ah0 ah0Var, boolean z) {
        ah0Var.getClass();
        this.a = ah0Var;
        this.b = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("device", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("is enabled", new gc0(this.b));
        gb0Var.b("third party sync toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThirdPartySyncToggled : ", sjk.e(new Pair("device", this.a), new Pair("is_enabled", Boolean.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqy)) {
            return false;
        }
        pqy pqyVar = (pqy) obj;
        return this.a == pqyVar.a && this.b == pqyVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ThirdPartySyncToggledEvent(device=" + this.a + ", is_enabled=" + this.b + ")";
    }
}
