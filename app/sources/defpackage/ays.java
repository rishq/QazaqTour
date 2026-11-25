package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ays implements sy0, xa0 {
    public final gh0 a;
    public final ko0 b;

    public ays(gh0 gh0Var, ko0 ko0Var) {
        this.a = gh0Var;
        this.b = ko0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        gh0 gh0Var = this.a;
        if (gh0Var != null) {
            linkedHashMapW.put("dismiss action", new sz0(gh0Var.getAnalyticsValue()));
        }
        ko0 ko0Var = this.b;
        if (ko0Var != null) {
            linkedHashMapW.put("screen", new sz0(ko0Var.getAnalyticsValue()));
        }
        gb0Var.b("remind me dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RemindMeDismissed : ", sjk.e(new Pair("dismiss_action", this.a), new Pair("screen", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ays)) {
            return false;
        }
        ays aysVar = (ays) obj;
        return this.a == aysVar.a && this.b == aysVar.b;
    }

    public final int hashCode() {
        gh0 gh0Var = this.a;
        int iHashCode = (gh0Var == null ? 0 : gh0Var.hashCode()) * 31;
        ko0 ko0Var = this.b;
        return iHashCode + (ko0Var != null ? ko0Var.hashCode() : 0);
    }

    public final String toString() {
        return "RemindMeDismissedEvent(dismiss_action=" + this.a + ", screen=" + this.b + ")";
    }
}
