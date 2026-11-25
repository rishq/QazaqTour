package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j2f {
    public final m2f a;
    public final long b;
    public final e2f c;

    public j2f(m2f m2fVar, long j, e2f e2fVar) {
        this.a = m2fVar;
        this.b = j;
        this.c = e2fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2f)) {
            return false;
        }
        j2f j2fVar = (j2f) obj;
        return this.a == j2fVar.a && this.b == j2fVar.b && Intrinsics.f(this.c, j2fVar.c);
    }

    public final int hashCode() {
        m2f m2fVar = this.a;
        int iB = u.b((m2fVar == null ? 0 : m2fVar.hashCode()) * 31, 31, this.b);
        e2f e2fVar = this.c;
        return iB + (e2fVar != null ? e2fVar.hashCode() : 0);
    }

    public final String toString() {
        return "Transition(loggedDegraded=" + this.a + ", degradedEnteredAtNanos=" + this.b + ", event=" + this.c + ")";
    }
}
