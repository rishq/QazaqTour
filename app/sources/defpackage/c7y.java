package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c7y implements sy0, xa0 {
    public final Boolean a;
    public final ou0 b;

    public c7y(Boolean bool, ou0 ou0Var) {
        ou0Var.getClass();
        this.a = bool;
        this.b = ou0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("pet cta shown", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("tagalong drawer location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("tagalong drawer viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongDrawerViewed : ", sjk.e(new Pair("pet_cta_shown", this.a), new Pair("tagalong_drawer_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7y)) {
            return false;
        }
        c7y c7yVar = (c7y) obj;
        return this.a.equals(c7yVar.a) && this.b == c7yVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TagalongDrawerViewedEvent(pet_cta_shown=" + this.a + ", tagalong_drawer_location=" + this.b + ")";
    }
}
