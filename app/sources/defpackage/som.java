package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class som implements sy0, xa0 {
    public final boolean a;
    public final gn0 b;

    public som(boolean z, gn0 gn0Var) {
        gn0Var.getClass();
        this.a = z;
        this.b = gn0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is enabled", new gc0(this.a));
        linkedHashMapW.put("setting", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("navigator setting changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSettingChanged : ", sjk.e(new Pair("is_enabled", Boolean.valueOf(this.a)), new Pair("setting", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof som)) {
            return false;
        }
        som somVar = (som) obj;
        return this.a == somVar.a && this.b == somVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NavigatorSettingChangedEvent(is_enabled=" + this.a + ", setting=" + this.b + ")";
    }
}
