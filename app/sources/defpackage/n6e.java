package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n6e extends w6e implements n1d {
    public final d7e a;
    public final l8j b;
    public final double c;
    public final gd20 d;

    public n6e(d7e d7eVar, l8j l8jVar, double d, gd20 gd20Var) {
        this.a = d7eVar;
        this.b = l8jVar;
        this.c = d;
        this.d = gd20Var;
    }

    @Override // defpackage.n1d
    public final l8j a() {
        return this.b;
    }

    @Override // defpackage.n1d
    public final double b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6e)) {
            return false;
        }
        n6e n6eVar = (n6e) obj;
        return this.a.equals(n6eVar.a) && this.b.equals(n6eVar.b) && Double.compare(this.c, n6eVar.c) == 0 && this.d.equals(n6eVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Accepted(inputLocation=" + this.a + ", filteredLocation=" + this.b + ", timestamp=" + this.c + ", residual=" + this.d + ")";
    }
}
