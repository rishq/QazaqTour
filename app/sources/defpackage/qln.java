package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qln implements tln {
    public final long a;
    public final gmn b;

    public qln(long j, gmn gmnVar) {
        gmnVar.getClass();
        this.a = j;
        this.b = gmnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qln)) {
            return false;
        }
        qln qlnVar = (qln) obj;
        return this.a == qlnVar.a && Intrinsics.f(this.b, qlnVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NavigateToObservationResult(observationLocalId=" + this.a + ", request=" + this.b + ")";
    }
}
