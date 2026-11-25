package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xdg extends leg {
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public xdg(int i, int i2) {
        super(i + "w" + i2 + "h");
        this.c = i;
        this.d = i2;
        e610 e610Var = f610.c;
        this.e = i2;
        this.f = i;
    }

    @Override // defpackage.leg
    public final int b() {
        return this.e;
    }

    @Override // defpackage.leg
    public final int c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xdg)) {
            return false;
        }
        xdg xdgVar = (xdg) obj;
        return this.c == xdgVar.c && this.d == xdgVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (Integer.hashCode(this.c) * 31);
    }

    public final String toString() {
        return fbu.e(this.c, this.d, "Dynamic(widthPx=", ", heightPx=", ")");
    }
}
