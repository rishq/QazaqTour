package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ufb implements xfb {
    public final qbw a;
    public final boolean b;

    public ufb(qbw qbwVar, boolean z) {
        qbwVar.getClass();
        this.a = qbwVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ufb)) {
            return false;
        }
        ufb ufbVar = (ufb) obj;
        return Intrinsics.f(this.a, ufbVar.a) && this.b == ufbVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SetBounds(bounds=" + this.a + ", reorientNorth=" + this.b + ")";
    }
}
