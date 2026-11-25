package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fqr implements sqr {
    public final smx b;
    public final nnx c;

    public fqr(smx smxVar, nnx nnxVar) {
        nnxVar.getClass();
        this.b = smxVar;
        this.c = nnxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fqr)) {
            return false;
        }
        fqr fqrVar = (fqr) obj;
        return this.b == fqrVar.b && Intrinsics.f(this.c, fqrVar.c);
    }

    public final int hashCode() {
        smx smxVar = this.b;
        return this.c.hashCode() + ((smxVar == null ? 0 : smxVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CrossPlatformError(platform=" + this.b + ", targetTier=" + this.c + ")";
    }
}
