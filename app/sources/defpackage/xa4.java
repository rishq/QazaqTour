package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xa4 extends gb4 {
    public final b1a a;
    public final t4i b;

    public xa4(b1a b1aVar, t4i t4iVar) {
        t4iVar.getClass();
        this.a = b1aVar;
        this.b = t4iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa4)) {
            return false;
        }
        xa4 xa4Var = (xa4) obj;
        return this.a.equals(xa4Var.a) && Intrinsics.f(this.b, xa4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ElevationGraphOverlay(elevationGraph=" + this.a + ", access=" + this.b + ")";
    }
}
