package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class li8 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public li8(String str, String str2, String str3, String str4) {
        d6e.y(str, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("full url", new sz0(this.a));
        linkedHashMapW.put("query params", new sz0(this.b));
        linkedHashMapW.put("url path", new sz0(this.c));
        linkedHashMapW.put("url scheme", new sz0(this.d));
        gb0Var.b("deep link navigation failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DeepLinkNavigationFailed : ", sjk.e(new Pair("full_url", this.a), new Pair("query_params", this.b), new Pair("url_path", this.c), new Pair("url_scheme", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li8)) {
            return false;
        }
        li8 li8Var = (li8) obj;
        return Intrinsics.f(this.a, li8Var.a) && this.b.equals(li8Var.b) && Intrinsics.f(this.c, li8Var.c) && Intrinsics.f(this.d, li8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("DeepLinkNavigationFailedEvent(full_url=", this.a, ", query_params=", this.b, ", url_path="), this.c, ", url_scheme=", this.d, ")");
    }
}
