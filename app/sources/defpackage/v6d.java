package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6d {
    public static final v6d d = new v6d(null, false, null);
    public final se8 a;
    public final boolean b;
    public final mf00 c;

    public v6d(se8 se8Var, boolean z, mf00 mf00Var) {
        this.a = se8Var;
        this.b = z;
        this.c = mf00Var;
    }

    public static v6d a(v6d v6dVar, se8 se8Var, boolean z, mf00 mf00Var, int i) {
        if ((i & 1) != 0) {
            se8Var = v6dVar.a;
        }
        if ((i & 2) != 0) {
            z = v6dVar.b;
        }
        if ((i & 4) != 0) {
            mf00Var = v6dVar.c;
        }
        v6dVar.getClass();
        return new v6d(se8Var, z, mf00Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6d)) {
            return false;
        }
        v6d v6dVar = (v6d) obj;
        return Intrinsics.f(this.a, v6dVar.a) && this.b == v6dVar.b && Intrinsics.f(this.c, v6dVar.c);
    }

    public final int hashCode() {
        se8 se8Var = this.a;
        int iB = jg3.b((se8Var == null ? 0 : se8Var.hashCode()) * 31, 31, this.b);
        mf00 mf00Var = this.c;
        return iB + (mf00Var != null ? mf00Var.hashCode() : 0);
    }

    public final String toString() {
        return "FlexMapDebugState(debugBoundingBox=" + this.a + ", debugTrailPinTarget=" + this.b + ", debugTrailPinOffsets=" + this.c + ")";
    }
}
