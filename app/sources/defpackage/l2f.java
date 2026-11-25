package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l2f {
    public final z2f a;
    public final boolean b;
    public final long c;
    public final m2f d;
    public final long e;
    public final e2f f;

    public l2f(z2f z2fVar, boolean z, long j, m2f m2fVar, long j2, e2f e2fVar) {
        this.a = z2fVar;
        this.b = z;
        this.c = j;
        this.d = m2fVar;
        this.e = j2;
        this.f = e2fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2f)) {
            return false;
        }
        l2f l2fVar = (l2f) obj;
        return this.a.equals(l2fVar.a) && this.b == l2fVar.b && this.c == l2fVar.c && this.d == l2fVar.d && this.e == l2fVar.e && Intrinsics.f(this.f, l2fVar.f);
    }

    public final int hashCode() {
        int iB = u.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        m2f m2fVar = this.d;
        int iB2 = u.b((iB + (m2fVar == null ? 0 : m2fVar.hashCode())) * 31, 31, this.e);
        e2f e2fVar = this.f;
        return iB2 + (e2fVar != null ? e2fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsReducerState(viewState=");
        sb.append(this.a);
        sb.append(", activelyRecording=");
        sb.append(this.b);
        sb.append(", gpsDegradedAtTimeNanos=");
        sb.append(this.c);
        sb.append(", loggedDegraded=");
        sb.append(this.d);
        u.B(this.e, ", degradedEnteredAtNanos=", ", pendingEvent=", sb);
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
