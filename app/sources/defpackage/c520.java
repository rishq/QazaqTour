package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c520 implements sy0, xa0 {
    public final ox0 a;
    public final ox0 b;

    public c520(ox0 ox0Var, ox0 ox0Var2) {
        ox0Var.getClass();
        ox0Var2.getClass();
        this.a = ox0Var;
        this.b = ox0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("new status", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("old status", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("user relationships privacy changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UserRelationshipsPrivacyChanged : ", sjk.e(new Pair("new_status", this.a), new Pair("old_status", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c520)) {
            return false;
        }
        c520 c520Var = (c520) obj;
        return this.a == c520Var.a && this.b == c520Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UserRelationshipsPrivacyChangedEvent(new_status=" + this.a + ", old_status=" + this.b + ")";
    }
}
