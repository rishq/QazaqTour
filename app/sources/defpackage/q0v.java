package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q0v {
    public final float a;
    public final int b;
    public final int c;
    public final x3f d;
    public final long e;
    public final p0v f;

    public q0v(float f, int i, int i2, x3f x3fVar, long j, p0v p0vVar) {
        x3fVar.getClass();
        p0vVar.getClass();
        this.a = f;
        this.b = i;
        this.c = i2;
        this.d = x3fVar;
        this.e = j;
        this.f = p0vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0v)) {
            return false;
        }
        q0v q0vVar = (q0v) obj;
        return Float.compare(this.a, q0vVar.a) == 0 && this.b == q0vVar.b && this.c == q0vVar.c && Intrinsics.f(this.d, q0vVar.d) && z1o.d(this.e, q0vVar.e) && this.f == q0vVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + u.b((this.d.hashCode() + d6e.a(this.c, d6e.a(this.b, Float.hashCode(this.a) * 31, 31), 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ScrubSelection(percentDistance=" + this.a + ", lineIndex=" + this.b + ", pointIndex=" + this.c + ", point=" + this.d + ", offset=" + z1o.k(this.e) + ", type=" + this.f + ")";
    }
}
