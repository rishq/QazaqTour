package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p5f {
    public final r2k a;
    public final ith b;

    public p5f(r2k r2kVar, ith ithVar) {
        r2kVar.getClass();
        ithVar.getClass();
        this.a = r2kVar;
        this.b = ithVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5f)) {
            return false;
        }
        p5f p5fVar = (p5f) obj;
        return Intrinsics.f(this.a, p5fVar.a) && Intrinsics.f(this.b, p5fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GridMenuItem(option=" + this.a + ", viewState=" + this.b + ")";
    }
}
