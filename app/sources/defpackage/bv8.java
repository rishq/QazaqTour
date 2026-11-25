package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bv8 implements sy0, xa0 {
    public final String a;

    public bv8(String str) {
        this.a = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "map id", linkedHashMapW);
        }
        gb0Var.b("delete downloaded map", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DeleteDownloadedMap : ", sjk.e(new Pair("map_id", this.a), new Pair("map_type", null), new Pair(mcp.ParkIdAttributeKey, null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bv8) && Intrinsics.f(this.a, ((bv8) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        return (str == null ? 0 : str.hashCode()) * 961;
    }

    public final String toString() {
        return d6e.B("DeleteDownloadedMapEvent(map_id=", this.a, ", map_type=null, park_id=null)");
    }
}
