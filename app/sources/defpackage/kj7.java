package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kj7 implements qj7 {
    public final long a;
    public final vie b;

    public kj7(long j, vie vieVar) {
        vieVar.getClass();
        this.a = j;
        this.b = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj7)) {
            return false;
        }
        kj7 kj7Var = (kj7) obj;
        return ulq.b(this.a, kj7Var.a) && Intrinsics.f(this.b, kj7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PoiPage(poiId=" + ulq.c(this.a) + ", poiCoordinate=" + this.b + ")";
    }
}
