package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q8x implements w8x {
    public final ufx a;
    public final ufx b;

    public q8x(ufx ufxVar, ufx ufxVar2) {
        ufxVar.getClass();
        ufxVar2.getClass();
        this.a = ufxVar;
        this.b = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8x)) {
            return false;
        }
        q8x q8xVar = (q8x) obj;
        return Intrinsics.f(this.a, q8xVar.a) && Intrinsics.f(this.b, q8xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Custom(backgroundColor=" + this.a + ", foregroundColor=" + this.b + ")";
    }
}
