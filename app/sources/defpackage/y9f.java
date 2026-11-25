package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y9f implements sy0, xa0 {
    public final String a;
    public final long b;

    public y9f(String str, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("section id", new sz0(this.a));
        linkedHashMapW.put("section index", new jz0(this.b));
        linkedHashMapW.put("section type", new sz0("area"));
        gb0Var.b("guide index section expanded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexSectionExpanded : ", sjk.e(new Pair("section_id", this.a), new Pair("section_index", Long.valueOf(this.b)), new Pair("section_type", "area")));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9f)) {
            return false;
        }
        y9f y9fVar = (y9f) obj;
        return Intrinsics.f(this.a, y9fVar.a) && this.b == y9fVar.b;
    }

    public final int hashCode() {
        return ((Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + 3002509;
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "GuideIndexSectionExpandedEvent(section_id=", this.a, ", section_index=");
        sbT.append(", section_type=area)");
        return sbT.toString();
    }
}
