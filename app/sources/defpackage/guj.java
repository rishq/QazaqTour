package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class guj {
    public final boolean a;
    public final boolean b;
    public final double c;
    public final boolean d;

    public guj(int i) {
        this((i & 1) == 0, false, 0.0d, (i & 8) == 0);
    }

    public static guj a(guj gujVar, boolean z, boolean z2, double d, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = gujVar.a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = gujVar.b;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            d = gujVar.c;
        }
        double d2 = d;
        if ((i & 8) != 0) {
            z3 = gujVar.d;
        }
        gujVar.getClass();
        return new guj(z4, z5, d2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof guj)) {
            return false;
        }
        guj gujVar = (guj) obj;
        return this.a == gujVar.a && this.b == gujVar.b && qt8.b(this.c, gujVar.c) && this.d == gujVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.a(this.c, jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        String strC = qt8.c(this.c);
        StringBuilder sbE = phd.e("MapControlsState(isRecenterButtonVisible=", this.a, ", isIn3dMode=", this.b, ", trackingButtonRotation=");
        sbE.append(strC);
        sbE.append(", compassButtonVisibility=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }

    public guj(boolean z, boolean z2, double d, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = d;
        this.d = z3;
    }
}
