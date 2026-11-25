package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1k implements sy0, xa0 {
    public final String a;
    public final String b;

    public b1k(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("layer uid", new sz0(this.a));
        linkedHashMapW.put("map id", new sz0(this.b));
        gb0Var.b("map layer download icon tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadIconTapped : ", sjk.e(new Pair("layer_id", this.a), new Pair("map_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1k)) {
            return false;
        }
        b1k b1kVar = (b1k) obj;
        return Intrinsics.f(this.a, b1kVar.a) && this.b.equals(b1kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("MapLayerDownloadIconTappedEvent(layer_id=", this.a, ", map_id=", this.b, ")");
    }
}
