package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9f implements sy0, xa0 {
    public final String a;
    public final long b;
    public final long c;
    public final String d;

    public w9f(long j, long j2, String str, String str2) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("current location", new sz0(this.a));
        linkedHashMapW.put("num guides", new jz0(this.b));
        linkedHashMapW.put("num parks", new jz0(this.c));
        linkedHashMapW.put("previous location", new sz0(this.d));
        gb0Var.b("guide index location changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexLocationChanged : ", sjk.e(new Pair("current_location", this.a), new Pair("num_guides", Long.valueOf(this.b)), new Pair("num_parks", Long.valueOf(this.c)), new Pair("previous_location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9f)) {
            return false;
        }
        w9f w9fVar = (w9f) obj;
        return this.a.equals(w9fVar.a) && this.b == w9fVar.b && this.c == w9fVar.c && this.d.equals(w9fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "GuideIndexLocationChangedEvent(current_location=", this.a, ", num_guides=");
        u.B(this.c, ", num_parks=", ", previous_location=", sbT);
        return u.p(sbT, this.d, ")");
    }
}
