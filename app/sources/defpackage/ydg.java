package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ydg extends leg {
    public final short c;
    public final short d;
    public final short e;
    public final short f;

    /* JADX WARN: Multi-variable type inference failed */
    public ydg(int i, int i2) {
        super(i + "x" + i2);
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
        if (!(obj instanceof ydg)) {
            return false;
        }
        ydg ydgVar = (ydg) obj;
        return this.c == ydgVar.c && this.d == ydgVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (Integer.hashCode(this.c) * 31);
    }

    public final String toString() {
        return fbu.e(this.c, this.d, "DynamicCrossSyntax(widthPx=", ", heightPx=", ")");
    }
}
