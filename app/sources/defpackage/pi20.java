package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pi20 {
    public static final pi20 d = new pi20(0, 0);
    public final int a;
    public final int b;
    public final float c;

    static {
        va20.L(0);
        va20.L(1);
        va20.L(3);
    }

    public pi20(int i, float f, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pi20) {
            pi20 pi20Var = (pi20) obj;
            if (this.a == pi20Var.a && this.b == pi20Var.b && this.c == pi20Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public pi20(int i, int i2) {
        this(i, 1.0f, i2);
    }
}
