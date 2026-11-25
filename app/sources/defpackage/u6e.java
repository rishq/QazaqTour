package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u6e extends w6e {
    public final d7e a;
    public final double b;
    public final y6e c;
    public final r6e d;

    public u6e(d7e d7eVar, double d, y6e y6eVar, r6e r6eVar) {
        y6eVar.getClass();
        this.a = d7eVar;
        this.b = d;
        this.c = y6eVar;
        this.d = r6eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6e)) {
            return false;
        }
        u6e u6eVar = (u6e) obj;
        return Intrinsics.f(this.a, u6eVar.a) && Double.compare(this.b, u6eVar.b) == 0 && this.c == u6eVar.c && Intrinsics.f(this.d, u6eVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31)) * 31;
        r6e r6eVar = this.d;
        return iHashCode + (r6eVar == null ? 0 : r6eVar.hashCode());
    }

    public final String toString() {
        return "Rejected(inputLocation=" + this.a + ", timestamp=" + this.b + ", reason=" + this.c + ", filtered=" + this.d + ")";
    }
}
