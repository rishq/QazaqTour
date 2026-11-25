package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r6e implements n1d {
    public final l8j a;
    public final double b;
    public final gd20 c;

    public r6e(l8j l8jVar, double d, gd20 gd20Var) {
        this.a = l8jVar;
        this.b = d;
        this.c = gd20Var;
    }

    @Override // defpackage.n1d
    public final l8j a() {
        return this.a;
    }

    @Override // defpackage.n1d
    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6e)) {
            return false;
        }
        r6e r6eVar = (r6e) obj;
        return this.a.equals(r6eVar.a) && Double.compare(this.b, r6eVar.b) == 0 && this.c.equals(r6eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Filtered(filteredLocation=" + this.a + ", timestamp=" + this.b + ", residual=" + this.c + ")";
    }
}
