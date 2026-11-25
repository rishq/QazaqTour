package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ut10 {
    public final tt10 a;
    public final tt10 b;
    public final tt10 c;
    public final tt10 d;
    public final tt10 e;
    public final tt10 f;
    public final tt10 g;

    public ut10(tt10 tt10Var, tt10 tt10Var2, tt10 tt10Var3, tt10 tt10Var4, tt10 tt10Var5, tt10 tt10Var6, tt10 tt10Var7) {
        this.a = tt10Var;
        this.b = tt10Var2;
        this.c = tt10Var3;
        this.d = tt10Var4;
        this.e = tt10Var5;
        this.f = tt10Var6;
        this.g = tt10Var7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut10)) {
            return false;
        }
        ut10 ut10Var = (ut10) obj;
        return this.a.equals(ut10Var.a) && this.b.equals(ut10Var.b) && this.c.equals(ut10Var.c) && this.d.equals(ut10Var.d) && this.e.equals(ut10Var.e) && this.f.equals(ut10Var.f) && this.g.equals(ut10Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "UserDetailNavOptionViewState(statsNavOption=" + this.a + ", photosNavOption=" + this.b + ", reviewsNavOption=" + this.c + ", activitiesNavOption=" + this.d + ", completedNavOption=" + this.e + ", listsNavOption=" + this.f + ", mapsNavOption=" + this.g + ")";
    }
}
