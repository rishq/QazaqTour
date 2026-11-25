package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ce20 {
    public final af1 a;
    public final ux9 b;

    public ce20(af1 af1Var, ux9 ux9Var) {
        this.a = af1Var;
        this.b = ux9Var;
    }

    public final ux9 a() {
        return this.b;
    }

    public final af1 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce20)) {
            return false;
        }
        ce20 ce20Var = (ce20) obj;
        return Intrinsics.f(this.a, ce20Var.a) && Intrinsics.f(this.b, ce20Var.b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.b + ", arcMode=ArcMode(value=0))";
    }
}
