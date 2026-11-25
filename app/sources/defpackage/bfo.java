package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bfo {
    public static final bfo e = new bfo(false, true, false, new vyc(y9a.b));
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final vyc d;

    public bfo(boolean z, boolean z2, boolean z3, vyc vycVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = vycVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfo)) {
            return false;
        }
        bfo bfoVar = (bfo) obj;
        return this.a == bfoVar.a && this.b == bfoVar.b && this.c == bfoVar.c && this.d.equals(bfoVar.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("OverFilteredViewState(showClearFiltersButton=", this.a, ", showZoomOutButton=", this.b, ", showClearSearchButton=");
        sbE.append(this.c);
        sbE.append(", appliedFilters=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }
}
