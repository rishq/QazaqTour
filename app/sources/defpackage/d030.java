package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d030 {
    public final e030 a;
    public final String b;
    public final Map c;
    public final Map d;
    public final List e;
    public final boolean f;

    public d030(e030 e030Var, String str, Map map, Map map2, List list, boolean z) {
        e030Var.getClass();
        str.getClass();
        list.getClass();
        this.a = e030Var;
        this.b = str;
        this.c = map;
        this.d = map2;
        this.e = list;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d030)) {
            return false;
        }
        d030 d030Var = (d030) obj;
        return this.a == d030Var.a && Intrinsics.f(this.b, d030Var.b) && this.c.equals(d030Var.c) && this.d.equals(d030Var.d) && Intrinsics.f(this.e, d030Var.e) && this.f == d030Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + fbu.b(yjx.a(yjx.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "WebCheckoutState(checkoutType=" + this.a + ", baseUrl=" + this.b + ", queryParams=" + this.c + ", requestHeaders=" + this.d + ", cookies=" + this.e + ", isGooglePayEnabled=" + this.f + ")";
    }
}
