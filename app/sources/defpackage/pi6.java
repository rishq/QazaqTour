package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pi6 {
    public final long a;
    public final float b;

    public pi6(long j, float f) {
        this.a = j;
        this.b = f;
    }

    public final long a() {
        return fuu.c(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi6)) {
            return false;
        }
        pi6 pi6Var = (pi6) obj;
        long j = pi6Var.a;
        int i = fuu.a;
        return this.a == j && Float.compare(this.b, pi6Var.b) == 0;
    }

    public final int hashCode() {
        int i = fuu.a;
        return Float.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("ContentZoomFactor(baseZoom=", d6e.B("BaseZoomFactor(value=", fuu.d(this.a), ")"), ", userZoom=", u.i("UserZoomFactor(value=", this.b, ")"), ")");
    }
}
