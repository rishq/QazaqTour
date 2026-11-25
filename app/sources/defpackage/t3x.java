package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t3x {
    public final Pair a;
    public final Pair b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Integer f;
    public final Integer g;

    public t3x(Pair pair, Pair pair2) {
        Integer numValueOf;
        Object obj = pair2.c;
        this.a = pair;
        this.b = pair2;
        Object obj2 = pair.c;
        Float f = (Float) obj2;
        Integer numValueOf2 = null;
        boolean z = ((f == null || f.floatValue() >= 0.97f) ? null : f) != null;
        this.c = z;
        Float f2 = (Float) obj;
        boolean z2 = ((f2 == null || f2.floatValue() >= 0.97f) ? null : f2) != null;
        this.d = z2;
        this.e = z2 || z;
        Float f3 = (Float) obj;
        if (f3 != null) {
            numValueOf = Integer.valueOf(z2 ? (int) (f3.floatValue() * 100.0f) : 100);
        } else {
            numValueOf = null;
        }
        this.f = numValueOf;
        Float f4 = (Float) obj2;
        if (f4 != null) {
            numValueOf2 = Integer.valueOf(z ? (int) (f4.floatValue() * 100.0f) : 100);
        }
        this.g = numValueOf2;
    }

    public final Integer a() {
        return this.g;
    }

    public final Integer b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3x)) {
            return false;
        }
        t3x t3xVar = (t3x) obj;
        return this.a.equals(t3xVar.a) && this.b.equals(t3xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapDownloadProgress(detail=" + this.a + ", overview=" + this.b + ")";
    }
}
