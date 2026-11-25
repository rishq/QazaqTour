package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xsk implements p73 {
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public xsk(boolean z, boolean z2, boolean z3) {
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public static xsk c(xsk xskVar, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = xskVar.b;
        }
        if ((i & 2) != 0) {
            z2 = xskVar.c;
        }
        if ((i & 4) != 0) {
            z3 = xskVar.d;
        }
        xskVar.getClass();
        return new xsk(z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsk)) {
            return false;
        }
        xsk xskVar = (xsk) obj;
        return this.b == xskVar.b && this.c == xskVar.c && this.d == xskVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        return u.m(")", phd.e("MediaViewState(gdprCheckboxRequireByRegion=", this.b, ", gdprCheckboxValue=", this.c, ", hasNetworkConnection="), this.d);
    }
}
