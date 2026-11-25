package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h3u implements fhm {
    public final f40 b;

    public h3u(f40 f40Var) {
        this.b = f40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h3u) && Intrinsics.f(this.b, ((h3u) obj).b);
    }

    public final int hashCode() {
        f40 f40Var = this.b;
        if (f40Var == null) {
            return 0;
        }
        return Long.hashCode(f40Var.a);
    }

    public final String toString() {
        return "CalculatedRouteDiscarded(rowId=" + this.b + ")";
    }
}
