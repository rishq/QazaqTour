package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m5k {
    public final b40 a;
    public final b40 b;

    public m5k(b40 b40Var, b40 b40Var2) {
        this.a = b40Var;
        this.b = b40Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5k)) {
            return false;
        }
        m5k m5kVar = (m5k) obj;
        return this.a.equals(m5kVar.a) && Intrinsics.f(this.b, m5kVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b40 b40Var = this.b;
        return iHashCode + (b40Var == null ? 0 : b40Var.hashCode());
    }

    public final String toString() {
        return "MapLookupResults(currentMap=" + this.a + ", originalMap=" + this.b + ")";
    }
}
