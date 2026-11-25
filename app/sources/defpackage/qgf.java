package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qgf implements sy0, xa0 {
    public final String a;
    public final ej0 b;

    public qgf(String str, ej0 ej0Var) {
        ej0Var.getClass();
        this.a = str;
        this.b = ej0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "park id", linkedHashMapW);
        }
        linkedHashMapW.put("source type", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("guides swiped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuidesSwiped : ", sjk.e(new Pair(mcp.ParkIdAttributeKey, this.a), new Pair("source_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgf)) {
            return false;
        }
        qgf qgfVar = (qgf) obj;
        return Intrinsics.f(this.a, qgfVar.a) && this.b == qgfVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "GuidesSwipedEvent(park_id=" + this.a + ", source_type=" + this.b + ")";
    }
}
