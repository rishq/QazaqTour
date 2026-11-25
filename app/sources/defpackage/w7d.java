package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w7d implements l7d, y9d, s9d {
    public final boolean a;
    public final rc4 b;
    public final vie c;

    public w7d(boolean z, rc4 rc4Var, vie vieVar) {
        rc4Var.getClass();
        this.a = z;
        this.b = rc4Var;
        this.c = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7d)) {
            return false;
        }
        w7d w7dVar = (w7d) obj;
        return this.a == w7dVar.a && Intrinsics.f(this.b, w7dVar.b) && Intrinsics.f(this.c, w7dVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
        vie vieVar = this.c;
        return iHashCode + (vieVar == null ? 0 : vieVar.hashCode());
    }

    public final String toString() {
        return "RecenterCamera(isRecenterButtonVisible=" + this.a + ", centerPointConfiguration=" + this.b + ", location=" + this.c + ")";
    }
}
