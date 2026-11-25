package defpackage;

import io.ktor.http.LinkHeader;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class suz implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public suz(String str, Long l, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("highlight type", new sz0(this.a));
        linkedHashMapW.put("index", new jz0(this.b.longValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "slug", linkedHashMapW);
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "subtitle", linkedHashMapW);
        }
        String str3 = this.e;
        if (str3 != null) {
            u.C(str3, LinkHeader.Parameters.Title, linkedHashMapW);
        }
        linkedHashMapW.put("trail id", new jz0(this.f));
        gb0Var.b("trail details highlight tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsHighlightTapped : ", sjk.e(new Pair("highlight_type", this.a), new Pair("index", this.b), new Pair("slug", this.c), new Pair("subtitle", this.d), new Pair(LinkHeader.Parameters.Title, this.e), new Pair("trail_id", Long.valueOf(this.f))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof suz)) {
            return false;
        }
        suz suzVar = (suz) obj;
        return this.a.equals(suzVar.a) && this.b.equals(suzVar.b) && Intrinsics.f(this.c, suzVar.c) && Intrinsics.f(this.d, suzVar.d) && Intrinsics.f(this.e, suzVar.e) && this.f == suzVar.f;
    }

    public final int hashCode() {
        int iE = coi.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return Long.hashCode(this.f) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("TrailDetailsHighlightTappedEvent(highlight_type=", this.a, ", index=", this.b, ", slug=");
        rr4.B(sbH, this.c, ", subtitle=", this.d, ", title=");
        sh5.t(this.f, this.e, ", trail_id=", sbH);
        sbH.append(")");
        return sbH.toString();
    }
}
