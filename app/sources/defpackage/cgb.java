package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cgb implements dgb {
    public final bj3 a;

    public cgb(bj3 bj3Var) {
        this.a = bj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cgb) && Intrinsics.f(this.a, ((cgb) obj).a);
    }

    @Override // defpackage.dgb
    public final dj3 getBounds() {
        return this.a;
    }

    public final int hashCode() {
        bj3 bj3Var = this.a;
        if (bj3Var == null) {
            return 0;
        }
        return bj3Var.hashCode();
    }

    public final String toString() {
        return "DistanceAwayBoundsUpdated(bounds=" + this.a + ")";
    }
}
