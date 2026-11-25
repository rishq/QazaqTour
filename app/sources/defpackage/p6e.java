package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p6e extends w6e implements n1d {
    public final d7e a;
    public final l8j b;
    public final double c;

    public p6e(d7e d7eVar, l8j l8jVar, double d) {
        this.a = d7eVar;
        this.b = l8jVar;
        this.c = d;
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
        if (!(obj instanceof p6e)) {
            return false;
        }
        p6e p6eVar = (p6e) obj;
        return this.a.equals(p6eVar.a) && this.b.equals(p6eVar.b) && Double.compare(this.c, p6eVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Initialized(inputLocation=");
        sb.append(this.a);
        sb.append(", filteredLocation=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return d6e.f(this.c, ")", sb);
    }
}
