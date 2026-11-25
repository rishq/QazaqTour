package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i100 implements v100 {
    public final long a;
    public final float b;

    public i100(long j, float f) {
        this.a = j;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i100)) {
            return false;
        }
        i100 i100Var = (i100) obj;
        return v30.b(this.a, i100Var.a) && fp9.b(this.b, i100Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("Permits(trailId=", v30.d(this.a), ", bottomPadding=", fp9.c(this.b), ")");
    }

    public i100(long j) {
        this(j, 0.0f);
    }
}
