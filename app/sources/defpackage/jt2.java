package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jt2 implements sbg {
    public final f6y a;
    public final long b;
    public final int c;
    public final Matrix d;
    public final int e;

    public jt2(f6y f6yVar, long j, int i, Matrix matrix, int i2) {
        if (f6yVar == null) {
            k530.j("Null tagBundle");
            throw null;
        }
        this.a = f6yVar;
        this.b = j;
        this.c = i;
        this.d = matrix;
        this.e = i2;
    }

    @Override // defpackage.sbg
    public final int a() {
        return this.c;
    }

    @Override // defpackage.sbg
    public final long b() {
        return this.b;
    }

    @Override // defpackage.sbg
    public final void c(z0b z0bVar) {
        z0bVar.d(this.c);
    }

    @Override // defpackage.sbg
    public final int d() {
        return this.e;
    }

    @Override // defpackage.sbg
    public final f6y e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jt2)) {
            return false;
        }
        jt2 jt2Var = (jt2) obj;
        return this.a.equals(jt2Var.a) && this.b == jt2Var.b && this.c == jt2Var.c && this.d.equals(jt2Var.d) && this.e == jt2Var.e;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return this.e ^ ((((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", rotationDegrees=");
        sb.append(this.c);
        sb.append(", sensorToBufferTransformMatrix=");
        sb.append(this.d);
        sb.append(", flashState=");
        return d6e.q(sb, "}", this.e);
    }
}
