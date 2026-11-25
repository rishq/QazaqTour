package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kcy {
    public final vie a;
    public final tev b;

    public kcy(vie vieVar, tev tevVar) {
        vieVar.getClass();
        tevVar.getClass();
        this.a = vieVar;
        this.b = tevVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcy)) {
            return false;
        }
        kcy kcyVar = (kcy) obj;
        return Intrinsics.f(this.a, kcyVar.a) && Intrinsics.f(this.b, kcyVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingTrialRun(origin=" + this.a + ", selectedPoint=" + this.b + ")";
    }
}
