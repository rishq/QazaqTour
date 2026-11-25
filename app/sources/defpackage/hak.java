package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class hak {
    public static final gak Companion = new gak();
    public final eak a;
    public final float b;

    public /* synthetic */ hak(int i, eak eakVar, float f) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, fak.a.getDescriptor());
            throw null;
        }
        this.a = eakVar;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hak)) {
            return false;
        }
        hak hakVar = (hak) obj;
        return Intrinsics.f(this.a, hakVar.a) && Float.compare(this.b, hakVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Location(location=" + this.a + ", percentAlongPolyline=" + this.b + ")";
    }
}
