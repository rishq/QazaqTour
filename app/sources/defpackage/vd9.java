package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vd9 {
    public final boolean a;
    public final boolean b;
    public final pav c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final byte g;

    public /* synthetic */ vd9(int i, int i2) {
        this((i & 1) != 0, (i & 2) != 0, pav.Inherit, false, false, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd9)) {
            return false;
        }
        vd9 vd9Var = (vd9) obj;
        return this.a == vd9Var.a && this.b == vd9Var.b && this.c == vd9Var.c && this.d == vd9Var.d && this.e == vd9Var.e && this.g == vd9Var.g;
    }

    public final int hashCode() {
        return (jg3.b(jg3.b((this.c.hashCode() + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 31;
    }

    public /* synthetic */ vd9(boolean z, boolean z2, pav pavVar, boolean z3, int i) {
        this(z, z2, pavVar, z3, true, "");
    }

    public /* synthetic */ vd9(int i) {
        this(true, true, (i & 4) != 0);
    }

    public vd9(boolean z, boolean z2, boolean z3) {
        this(z, z2, pav.Inherit, z3, 224);
    }

    public vd9(boolean z, boolean z2, pav pavVar, boolean z3, boolean z4, String str) {
        this.a = z;
        this.b = z2;
        this.c = pavVar;
        this.d = z3;
        this.e = z4;
        this.f = str;
        this.g = (byte) 2;
    }
}
