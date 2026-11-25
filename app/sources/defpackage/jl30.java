package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jl30 {
    public final String a;
    public final String b;
    public final String c;

    public jl30(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl30)) {
            return false;
        }
        jl30 jl30Var = (jl30) obj;
        return Intrinsics.f(this.a, jl30Var.a) && Intrinsics.f(this.b, jl30Var.b) && Intrinsics.f(this.c, jl30Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("JSConsoleMessage(type=", this.a, ", level=", this.b, ", message="), this.c, ")");
    }
}
