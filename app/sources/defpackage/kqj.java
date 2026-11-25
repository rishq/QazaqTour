package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kqj implements sy0, xa0 {
    public final Double a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public kqj(Double d, String str, long j, String str2, String str3, String str4, String str5) {
        str3.getClass();
        str4.getClass();
        this.a = d;
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("duration", new wc0(this.a.doubleValue()));
        linkedHashMapW.put("error", new sz0(this.b));
        linkedHashMapW.put("map bundle id", new jz0(this.c));
        linkedHashMapW.put("map download attempt id", new sz0(this.d));
        linkedHashMapW.put("map download id", new sz0(this.e));
        linkedHashMapW.put("map id", new sz0(this.f));
        linkedHashMapW.put("map layer id", new sz0(this.g));
        gb0Var.b("map bundle download failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapBundleDownloadFailed : ", sjk.e(new Pair("duration", this.a), new Pair("error", this.b), new Pair("map_bundle_id", Long.valueOf(this.c)), new Pair("map_download_attempt_id", this.d), new Pair("map_download_id", this.e), new Pair("map_id", this.f), new Pair("map_layer_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqj)) {
            return false;
        }
        kqj kqjVar = (kqj) obj;
        return this.a.equals(kqjVar.a) && this.b.equals(kqjVar.b) && this.c == kqjVar.c && this.d.equals(kqjVar.d) && Intrinsics.f(this.e, kqjVar.e) && Intrinsics.f(this.f, kqjVar.f) && this.g.equals(kqjVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a(fbu.a(fbu.a(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapBundleDownloadFailedEvent(duration=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", map_bundle_id=");
        jg3.j(this.c, ", map_download_attempt_id=", this.d, sb);
        rr4.B(sb, ", map_download_id=", this.e, ", map_id=", this.f);
        return u.q(sb, ", map_layer_id=", this.g, ")");
    }
}
