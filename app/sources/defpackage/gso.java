package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gso {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final boolean i;
    public final float j;

    public gso(int i, int i2, int i3, boolean z) {
        float f;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        boolean z2 = i == 1;
        this.e = z2;
        boolean z3 = i == i2;
        this.f = z3;
        this.g = i != 1 || z;
        float f2 = 1.0f;
        if (i2 > 1 || !z) {
            f = (z || !z2) ? 1.0f : 0.25f;
        } else {
            f = 0.0f;
        }
        this.h = f;
        this.i = i != i2 || z;
        if (i2 <= 1 && z) {
            f2 = 0.0f;
        } else if (!z && z3) {
            f2 = 0.25f;
        }
        this.j = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gso)) {
            return false;
        }
        gso gsoVar = (gso) obj;
        return this.a == gsoVar.a && this.b == gsoVar.b && this.c == gsoVar.c && this.d == gsoVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "PaddleViewState(itemNumber=", ", totalItems=", ", xOutOfYTextResId=");
        sbS.append(this.c);
        sbS.append(", loopEnabled=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
