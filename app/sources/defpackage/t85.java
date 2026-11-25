package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t85 implements sy0, xa0 {
    public final cf0 a;

    public t85(cf0 cf0Var) {
        cf0Var.getClass();
        this.a = cf0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("community metadata section clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityMetadataSectionClicked : ", rjk.b(new Pair("action", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t85) && this.a == ((t85) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CommunityMetadataSectionClickedEvent(action=" + this.a + ")";
    }
}
