package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n2s {
    public final boolean a;
    public final long b;
    public final m2s c;
    public final long d;
    public final z1o e;
    public final long f;

    public n2s(boolean z, long j, m2s m2sVar, long j2, z1o z1oVar, long j3) {
        this.a = z;
        this.b = j;
        this.c = m2sVar;
        this.d = j2;
        this.e = z1oVar;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n2s) {
            n2s n2sVar = (n2s) obj;
            if (this.a == n2sVar.a) {
                long j = n2sVar.b;
                int i = fuu.a;
                if (this.b == j && this.c.equals(n2sVar.c) && z1o.d(this.d, n2sVar.d) && Intrinsics.f(this.e, n2sVar.e) && bhw.b(this.f, n2sVar.f) && Float.compare(0.0f, 0.0f) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        int i = fuu.a;
        int iB = u.b((this.c.hashCode() + u.b(iHashCode, 31, this.b)) * 31, 31, this.d);
        z1o z1oVar = this.e;
        return Float.hashCode(0.0f) + u.b((iB + (z1oVar == null ? 0 : Long.hashCode(z1oVar.a))) * 31, 31, this.f);
    }

    public final String toString() {
        return "RealZoomableContentTransformation(isSpecified=" + this.a + ", scale=" + fuu.d(this.b) + ", scaleMetadata=" + this.c + ", offset=" + z1o.k(this.d) + ", centroid=" + this.e + ", contentSize=" + bhw.g(this.f) + ", rotationZ=0.0)";
    }
}
