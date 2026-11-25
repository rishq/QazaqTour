package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x8o {
    public final tby a;
    public final long b;

    public x8o(tby tbyVar, long j) {
        tbyVar.getClass();
        this.a = tbyVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8o)) {
            return false;
        }
        x8o x8oVar = (x8o) obj;
        return Intrinsics.f(this.a, x8oVar.a) && z1o.d(this.b, x8oVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenTapAnywhereMenu(viewState=" + this.a + ", tapOffset=" + z1o.k(this.b) + ")";
    }
}
