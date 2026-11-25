package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mqj implements sy0, xa0 {
    public final double a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;

    public mqj(double d, long j, String str, String str2, String str3, String str4, long j2, long j3) {
        str2.getClass();
        str3.getClass();
        this.a = d;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j2;
        this.h = j3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("duration", new wc0(this.a));
        linkedHashMapW.put("map bundle id", new jz0(this.b));
        linkedHashMapW.put("map download attempt id", new sz0(this.c));
        linkedHashMapW.put("map download id", new sz0(this.d));
        linkedHashMapW.put("map id", new sz0(this.e));
        linkedHashMapW.put("map layer id", new sz0(this.f));
        linkedHashMapW.put("resource size bytes", new jz0(this.g));
        linkedHashMapW.put("tile count", new jz0(this.h));
        gb0Var.b("map bundle download succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapBundleDownloadSucceeded : ", sjk.e(new Pair("duration", Double.valueOf(this.a)), new Pair("map_bundle_id", Long.valueOf(this.b)), new Pair("map_download_attempt_id", this.c), new Pair("map_download_id", this.d), new Pair("map_id", this.e), new Pair("map_layer_id", this.f), new Pair("resource_size_bytes", Long.valueOf(this.g)), new Pair("tile_count", Long.valueOf(this.h))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqj)) {
            return false;
        }
        mqj mqjVar = (mqj) obj;
        return Double.compare(this.a, mqjVar.a) == 0 && this.b == mqjVar.b && this.c.equals(mqjVar.c) && Intrinsics.f(this.d, mqjVar.d) && Intrinsics.f(this.e, mqjVar.e) && this.f.equals(mqjVar.f) && this.g == mqjVar.g && this.h == mqjVar.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + u.b(fbu.a(fbu.a(fbu.a(fbu.a(u.b(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("MapBundleDownloadSucceededEvent(duration=", this.a, ", map_bundle_id=");
        jg3.j(this.b, ", map_download_attempt_id=", this.c, sbT);
        rr4.B(sbT, ", map_download_id=", this.d, ", map_id=", this.e);
        cy3.s(sbT, ", map_layer_id=", this.f, ", resource_size_bytes=");
        sbT.append(this.g);
        return hza.c(this.h, ", tile_count=", ")", sbT);
    }
}
