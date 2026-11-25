package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j13 implements k13 {
    public final ufx b;
    public final ufx c;
    public final float d;

    public j13(ufx ufxVar, ufx ufxVar2, float f) {
        this.b = ufxVar;
        this.c = ufxVar2;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j13)) {
            return false;
        }
        j13 j13Var = (j13) obj;
        return this.b.equals(j13Var.b) && this.c.equals(j13Var.c) && Float.compare(this.d, j13Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.c(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Solid(defaultColor=");
        sb.append(this.b);
        sb.append(", activeColor=");
        sb.append(this.c);
        sb.append(", activeAlpha=");
        return cy3.g(this.d, ")", sb);
    }
}
