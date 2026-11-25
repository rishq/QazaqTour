package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lqj implements sy0, xa0 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public lqj(String str, String str2, String str3, String str4, long j) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map bundle id", new jz0(this.a));
        linkedHashMapW.put("map download attempt id", new sz0(this.b));
        linkedHashMapW.put("map download id", new sz0(this.c));
        linkedHashMapW.put("map id", new sz0(this.d));
        linkedHashMapW.put("map layer id", new sz0(this.e));
        gb0Var.b("map bundle download started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapBundleDownloadStarted : ", sjk.e(new Pair("map_bundle_id", Long.valueOf(this.a)), new Pair("map_download_attempt_id", this.b), new Pair("map_download_id", this.c), new Pair("map_id", this.d), new Pair("map_layer_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lqj)) {
            return false;
        }
        lqj lqjVar = (lqj) obj;
        return this.a == lqjVar.a && Intrinsics.f(this.b, lqjVar.b) && Intrinsics.f(this.c, lqjVar.c) && Intrinsics.f(this.d, lqjVar.d) && this.e.equals(lqjVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "MapBundleDownloadStartedEvent(map_bundle_id=", ", map_download_attempt_id=", this.b);
        rr4.B(sbS, ", map_download_id=", this.c, ", map_id=", this.d);
        return u.q(sbS, ", map_layer_id=", this.e, ")");
    }
}
