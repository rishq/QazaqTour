package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class baf implements sy0, xa0 {
    public final String a;
    public final long b;
    public final long c;

    public baf(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a));
        linkedHashMapW.put("num guides", new jz0(this.b));
        linkedHashMapW.put("num parks", new jz0(this.c));
        gb0Var.b("guide index viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexViewed : ", sjk.e(new Pair("location", this.a), new Pair("num_guides", Long.valueOf(this.b)), new Pair("num_parks", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof baf)) {
            return false;
        }
        baf bafVar = (baf) obj;
        return this.a.equals(bafVar.a) && this.b == bafVar.b && this.c == bafVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", num_parks=", ")", u.t(this.b, "GuideIndexViewedEvent(location=", this.a, ", num_guides="));
    }
}
