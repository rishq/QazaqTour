package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vrx {
    public final apy a;
    public final x8g b;
    public final apy c;
    public final x8g d;

    public vrx(apy apyVar, apy apyVar2) {
        mx8 mx8Var = mx8.a;
        ex8 ex8Var = ex8.x;
        ex8 ex8Var2 = ex8.y;
        this.a = apyVar;
        this.b = ex8Var;
        this.c = apyVar2;
        this.d = ex8Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vrx)) {
            return false;
        }
        vrx vrxVar = (vrx) obj;
        return this.a.equals(vrxVar.a) && this.b.equals(vrxVar.b) && this.c.equals(vrxVar.c) && this.d.equals(vrxVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + cy3.b((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31, 31, this.c.a);
    }

    public final String toString() {
        return "SunriseSunsetInfo(sunriseText=" + this.a + ", sunriseIconSource=" + this.b + ", sunsetText=" + this.c + ", sunsetIconSource=" + this.d + ")";
    }
}
