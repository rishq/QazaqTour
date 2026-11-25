package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fwq {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final short f;

    public fwq(boolean z, boolean z2, boolean z3, pav pavVar, boolean z4) {
        bx9 bx9Var = o81.a;
        int i = !z ? 262152 : 262144;
        i = pavVar == pav.SecureOn ? i | 8192 : i;
        i = z4 ? i : i | 512;
        boolean z5 = pavVar == pav.Inherit;
        this.a = i;
        this.b = z5;
        this.c = z2;
        this.d = z3;
        this.e = true;
        this.f = (short) 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwq)) {
            return false;
        }
        fwq fwqVar = (fwq) obj;
        return this.a == fwqVar.a && this.b == fwqVar.b && this.c == fwqVar.c && this.d == fwqVar.d && this.e == fwqVar.e && this.f == fwqVar.f;
    }

    public final int hashCode() {
        return (jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }

    public /* synthetic */ fwq(int i, int i2) {
        this(true, pav.Inherit, (i & 8) != 0);
    }

    public fwq(boolean z, pav pavVar, boolean z2) {
        this(z, true, true, pavVar, z2);
    }
}
