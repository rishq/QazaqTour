package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lam {
    public static final kam Companion = new kam();
    public final long a;
    public final double b;
    public final long c;
    public final ugz d;

    public /* synthetic */ lam(int i, long j, double d, long j2, ugz ugzVar) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, jam.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = d;
        this.c = j2;
        this.d = ugzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lam)) {
            return false;
        }
        lam lamVar = (lam) obj;
        return this.a == lamVar.a && Double.compare(this.b, lamVar.b) == 0 && this.c == lamVar.c && Intrinsics.f(this.d, lamVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "NavigatorDetectedTrail(trailRemoteId=", ", onTrailDistanceFromTrailhead=");
        sbP.append(this.b);
        u.B(this.c, ", detectedEpochMillis=", ", boundingBox=", sbP);
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }

    public lam(long j, double d, long j2, ugz ugzVar) {
        this.a = j;
        this.b = d;
        this.c = j2;
        this.d = ugzVar;
    }
}
