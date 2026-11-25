package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tkm implements ukm {
    public final t60 a;
    public final String b;
    public final Boolean c;

    public tkm(t60 t60Var, String str, Boolean bool) {
        str.getClass();
        this.a = t60Var;
        this.b = str;
        this.c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tkm)) {
            return false;
        }
        tkm tkmVar = (tkm) obj;
        return Intrinsics.f(this.a, tkmVar.a) && Intrinsics.f(this.b, tkmVar.b) && Intrinsics.f(this.c, tkmVar.c);
    }

    public final int hashCode() {
        t60 t60Var = this.a;
        int iA = fbu.a((t60Var == null ? 0 : t60Var.hashCode()) * 31, 31, this.b);
        Boolean bool = this.c;
        return iA + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Route(trail=" + this.a + ", displayName=" + this.b + ", isRouteDownloaded=" + this.c + ")";
    }
}
