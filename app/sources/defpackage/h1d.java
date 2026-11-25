package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h1d {
    public final double a;
    public final id20 b;
    public final id20 c;
    public final boolean d;

    public h1d(double d, id20 id20Var, id20 id20Var2, boolean z) {
        id20Var.getClass();
        id20Var2.getClass();
        this.a = d;
        this.b = id20Var;
        this.c = id20Var2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1d)) {
            return false;
        }
        h1d h1dVar = (h1d) obj;
        return Double.compare(this.a, h1dVar.a) == 0 && Intrinsics.f(this.b, h1dVar.b) && Intrinsics.f(this.c, h1dVar.c) && this.d == h1dVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FilterUpdateData(updateTimestamp=" + this.a + ", noiseDensity=" + this.b + ", measurementNoise=" + this.c + ", shouldUpdateSpeedStats=" + this.d + ")";
    }
}
