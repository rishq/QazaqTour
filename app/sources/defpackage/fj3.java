package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fj3 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    static {
        new fj3(0, 0, 0, 0);
    }

    public fj3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        if (i > i3) {
            wg3.l(d6e.l("Left must be less than or equal to right, left: ", i, i3, ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        wg3.l(d6e.l("top must be less than or equal to bottom, top: ", i2, i4, ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fj3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        fj3 fj3Var = (fj3) obj;
        return this.a == fj3Var.a && this.b == fj3Var.b && this.c == fj3Var.c && this.d == fj3Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(fj3.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.a);
        sb.append(',');
        sb.append(this.b);
        sb.append(',');
        sb.append(this.c);
        sb.append(',');
        return d6e.q(sb, "] }", this.d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fj3(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        rect.getClass();
    }
}
