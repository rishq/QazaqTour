package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mmw implements sy0, xa0 {
    public final kh0 a;
    public final Long b;
    public final String c;

    public mmw(kh0 kh0Var, Long l, String str) {
        kh0Var.getClass();
        str.getClass();
        this.a = kh0Var;
        this.b = l;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("index", new jz0(this.b.longValue()));
        linkedHashMapW.put("trail id", new sz0(this.c));
        gb0Var.b("smart download trail clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartDownloadTrailClicked : ", sjk.e(new Pair("download_location", this.a), new Pair("index", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mmw)) {
            return false;
        }
        mmw mmwVar = (mmw) obj;
        return this.a == mmwVar.a && this.b.equals(mmwVar.b) && Intrinsics.f(this.c, mmwVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + coi.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartDownloadTrailClickedEvent(download_location=");
        sb.append(this.a);
        sb.append(", index=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return u.p(sb, this.c, ")");
    }
}
