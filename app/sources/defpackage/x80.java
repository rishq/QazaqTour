package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x80 {
    public final n3l a;
    public final mx10 b;

    public x80(n3l n3lVar, mx10 mx10Var) {
        mx10Var.getClass();
        this.a = n3lVar;
        this.b = mx10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) obj;
        return Intrinsics.f(this.a, x80Var.a) && this.b == x80Var.b;
    }

    public final int hashCode() {
        n3l n3lVar = this.a;
        return this.b.hashCode() + ((n3lVar == null ? 0 : Double.hashCode(n3lVar.a)) * 31);
    }

    public final String toString() {
        return "Progress(userOnTrailDistance=" + this.a + ", userDirection=" + this.b + ")";
    }

    public /* synthetic */ x80() {
        this(null, mx10.Forward);
    }
}
