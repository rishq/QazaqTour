package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f1k implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;

    public f1k(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "map download id", linkedHashMapW);
        }
        u.C(this.b, "map id", linkedHashMapW);
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "map layer id", linkedHashMapW);
        }
        gb0Var.b("map layer download retries limit reached", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadRetriesLimitReached : ", sjk.e(new Pair("map_download_id", this.a), new Pair("map_id", this.b), new Pair("map_layer_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1k)) {
            return false;
        }
        f1k f1kVar = (f1k) obj;
        return Intrinsics.f(this.a, f1kVar.a) && this.b.equals(f1kVar.b) && Intrinsics.f(this.c, f1kVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iA = fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.p(rr4.w("MapLayerDownloadRetriesLimitReachedEvent(map_download_id=", this.a, ", map_id=", this.b, ", map_layer_id="), this.c, ")");
    }
}
