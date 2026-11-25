package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cpt {
    public final double a;
    public final ept b;
    public final tfx c;
    public final vfx d;
    public final float e;
    public final y3e f;

    public cpt(double d, ept eptVar, float f, gh5 gh5Var, int i) {
        tfx tfxVar = xy8.d;
        eptVar = (i & 2) != 0 ? ept.Whole : eptVar;
        if ((i & 4) != 0) {
            mx8 mx8Var = zfx.a;
            tfxVar = l29.d;
        }
        mx8 mx8Var2 = zfx.a;
        vy8 vy8Var = vy8.d;
        f = (i & 16) != 0 ? 24.0f : f;
        gh5Var = (i & 32) != 0 ? oy2.f : gh5Var;
        eptVar.getClass();
        this.a = d;
        this.b = eptVar;
        this.c = tfxVar;
        this.d = vy8Var;
        this.e = f;
        this.f = gh5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cpt)) {
            return false;
        }
        cpt cptVar = (cpt) obj;
        return Double.compare(this.a, cptVar.a) == 0 && this.b == cptVar.b && this.c.equals(cptVar.c) && this.d.equals(cptVar.d) && fp9.b(this.e, cptVar.e) && this.f.equals(cptVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + h18.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31, this.e, 31);
    }

    public final String toString() {
        return "Props(rating=" + this.a + ", stepSize=" + this.b + ", fillColor=" + this.c + ", emptyColor=" + this.d + ", starSize=" + fp9.c(this.e) + ", endContent=" + this.f + ")";
    }
}
