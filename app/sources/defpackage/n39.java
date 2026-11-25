package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n39 implements j39 {
    public final float b;
    public final float c;
    public final zqd d;

    public n39(float f, float f2, zqd zqdVar) {
        this.b = f;
        this.c = f2;
        this.d = zqdVar;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n39)) {
            return false;
        }
        n39 n39Var = (n39) obj;
        return Float.compare(this.b, n39Var.b) == 0 && Float.compare(this.c, n39Var.c) == 0 && this.d.equals(n39Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + h18.b(Float.hashCode(this.b) * 31, this.c, 31);
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return roy.l(4294967296L, this.d.a(f));
    }

    @Override // defpackage.j39
    public final float t(long j) {
        if (soy.a(qoy.b(j), 4294967296L)) {
            return this.d.b(qoy.c(j));
        }
        k530.f("Only Sp can convert to Px");
        return 0.0f;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.b + ", fontScale=" + this.c + ", converter=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.c;
    }
}
