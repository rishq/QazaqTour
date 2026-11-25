package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class r3f {
    public static final q3f Companion = new q3f();
    public final float a;
    public final String b;

    public /* synthetic */ r3f(float f, int i, String str) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, p3f.a.getDescriptor());
            throw null;
        }
        this.a = f;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3f)) {
            return false;
        }
        r3f r3fVar = (r3f) obj;
        return Float.compare(this.a, r3fVar.a) == 0 && Intrinsics.f(this.b, r3fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GradientRgb(offset=" + this.a + ", color=" + this.b + ")";
    }
}
