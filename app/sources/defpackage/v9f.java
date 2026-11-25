package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v9f implements sy0, xa0 {
    public final String a;
    public final cj0 b;

    public v9f(String str, cj0 cj0Var, int i) {
        str = (i & 1) != 0 ? null : str;
        cj0Var.getClass();
        this.a = str;
        this.b = cj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "guide id", linkedHashMapW);
        }
        linkedHashMapW.put("guide index location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("guide index clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexClicked : ", sjk.e(new Pair("guide_id", this.a), new Pair("guide_index_location", this.b), new Pair(mcp.ParkIdAttributeKey, null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9f)) {
            return false;
        }
        v9f v9fVar = (v9f) obj;
        return Intrinsics.f(this.a, v9fVar.a) && this.b == v9fVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
    }

    public final String toString() {
        return "GuideIndexClickedEvent(guide_id=" + this.a + ", guide_index_location=" + this.b + ", park_id=null)";
    }
}
