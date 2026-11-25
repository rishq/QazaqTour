package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n7d implements l7d, s9d {
    public final vie a;
    public final e9d b;

    public n7d(vie vieVar, e9d e9dVar) {
        vieVar.getClass();
        this.a = vieVar;
        this.b = e9dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7d)) {
            return false;
        }
        n7d n7dVar = (n7d) obj;
        return Intrinsics.f(this.a, n7dVar.a) && Intrinsics.f(this.b, n7dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        e9d e9dVar = this.b;
        return iHashCode + (e9dVar == null ? 0 : e9dVar.hashCode());
    }

    public final String toString() {
        return "MoveToPoint(point=" + this.a + ", padding=" + this.b + ")";
    }
}
