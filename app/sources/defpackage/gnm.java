package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gnm {
    public final int a;
    public final wbv b;
    public final cuq c;
    public final qbw d;

    public gnm(int i, wbv wbvVar, cuq cuqVar, qbw qbwVar) {
        this.a = i;
        this.b = wbvVar;
        this.c = cuqVar;
        this.d = qbwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gnm)) {
            return false;
        }
        gnm gnmVar = (gnm) obj;
        return this.a == gnmVar.a && this.b == gnmVar.b && this.c.equals(gnmVar.c) && Intrinsics.f(this.d, gnmVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        wbv wbvVar = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (wbvVar == null ? 0 : wbvVar.hashCode())) * 31)) * 31;
        qbw qbwVar = this.d;
        return iHashCode2 + (qbwVar != null ? qbwVar.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorSegmentLine(index=" + this.a + ", color=" + this.b + ", polyline=" + this.c + ", bounds=" + this.d + ")";
    }
}
