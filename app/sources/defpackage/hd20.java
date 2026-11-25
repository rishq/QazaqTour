package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hd20 {
    public float a;
    public float b;
    public float c;

    public hd20(hd20 hd20Var) {
        gfj.X(hd20Var, "Parameter \"v\" was null.");
        b(hd20Var);
    }

    public final hd20 a(float f) {
        return new hd20(this.a * f, this.b * f, this.c * f);
    }

    public final void b(hd20 hd20Var) {
        gfj.X(hd20Var, "Parameter \"v\" was null.");
        this.a = hd20Var.a;
        this.b = hd20Var.b;
        this.c = hd20Var.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hd20)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        hd20 hd20Var = (hd20) obj;
        return u2j.A(this.c, hd20Var.c) & u2j.A(this.a, hd20Var.a) & u2j.A(this.b, hd20Var.b);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.c) + ((Float.floatToIntBits(this.b) + ((Float.floatToIntBits(this.a) + 31) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", z=");
        return cy3.g(this.c, "]", sb);
    }

    public hd20(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public hd20() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }
}
