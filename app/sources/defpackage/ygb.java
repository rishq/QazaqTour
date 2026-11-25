package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ygb {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public ygb(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygb)) {
            return false;
        }
        ygb ygbVar = (ygb) obj;
        return this.a == ygbVar.a && this.b == ygbVar.b && this.c == ygbVar.c && this.d == ygbVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", isImageLayersEntryPoint=", ")", phd.e("LayerAnd3dPill(is3dAvailable=", this.a, ", isIn3dMode=", this.b, ", isVisible="), this.c, this.d);
    }
}
