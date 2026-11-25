package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s5z {
    public static final s5z e = new s5z(63);
    public static final s5z f = new s5z(40);
    public static final s5z g = new s5z(47);
    public static final s5z h = new s5z(43);
    public static final s5z i = new s5z(41);
    public static final s5z j = new s5z(62);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public s5z(int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        boolean z3 = (i2 & 4) == 0;
        boolean z4 = (i2 & 16) == 0;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5z)) {
            return false;
        }
        s5z s5zVar = (s5z) obj;
        return this.a == s5zVar.a && this.b == s5zVar.b && this.c == s5zVar.c && this.d == s5zVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + jg3.b(jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, false), 31, this.d);
    }

    public final String toString() {
        return rr4.m(", cooldownAfterPlusUpgrade=false, showToPeakUsers=", ", showWithDeeplink=true)", phd.e("TooltipVisibility(showToNewFreeUsers=", this.a, ", showToTenuredFreeUsers=", this.b, ", showToPlusUsers="), this.c, this.d);
    }
}
