package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ej30 {
    public final int a;
    public final int b;
    public final int c;

    public ej30(int i) {
        int i2 = (i & 2) != 0 ? 50 : 30;
        int i3 = (i & 4) != 0 ? 10 : 48;
        this.a = 200;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej30)) {
            return false;
        }
        ej30 ej30Var = (ej30) obj;
        return this.a == ej30Var.a && this.b == ej30Var.b && this.c == ej30Var.c;
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31)) * 31) + 1;
    }

    public final String toString() {
        return d6e.q(d6e.s(this.a, this.b, "WireframeImageConfig(maxImageDimension=", ", imageQuality=", ", minImageSize="), ", captureImages=true)", this.c);
    }
}
