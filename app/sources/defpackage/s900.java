package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s900 {
    public final r900 a;
    public final String b;
    public final String c;
    public final String d;

    public s900(r900 r900Var, String str, String str2, String str3) {
        r900Var.getClass();
        this.a = r900Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s900)) {
            return false;
        }
        s900 s900Var = (s900) obj;
        return this.a == s900Var.a && this.b.equals(s900Var.b) && this.c.equals(s900Var.c) && Intrinsics.f(this.d, s900Var.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailHighlight(type=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subtitle=");
        return rr4.r(sb, this.c, ", slug=", this.d, ")");
    }
}
