package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qj8 implements sy0, xa0 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;

    public qj8(boolean z, String str, String str2, String str3, String str4) {
        d6e.y(str, str3, str4);
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("full url", new sz0(this.a));
        linkedHashMapW.put("is new parser", new gc0(true));
        linkedHashMapW.put("status", new gc0(this.b));
        linkedHashMapW.put("query params", new sz0(this.c));
        linkedHashMapW.put("url path", new sz0(this.d));
        linkedHashMapW.put("url scheme", new sz0(this.e));
        gb0Var.b("deep linked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DeepLinked : ", sjk.e(new Pair("full_url", this.a), new Pair("is_new_parser", Boolean.TRUE), new Pair("parse_success", Boolean.valueOf(this.b)), new Pair("query_params", this.c), new Pair("url_path", this.d), new Pair("url_scheme", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj8)) {
            return false;
        }
        qj8 qj8Var = (qj8) obj;
        return Intrinsics.f(this.a, qj8Var.a) && this.b == qj8Var.b && this.c.equals(qj8Var.c) && Intrinsics.f(this.d, qj8Var.d) && Intrinsics.f(this.e, qj8Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(jg3.b(jg3.b(this.a.hashCode() * 31, 31, true), 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "DeepLinkedEvent(full_url=", this.a, ", is_new_parser=true, parse_success=", ", query_params=");
        rr4.B(sbR, this.c, ", url_path=", this.d, ", url_scheme=");
        return u.p(sbR, this.e, ")");
    }
}
