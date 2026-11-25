package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gab implements kab {
    public final String a;
    public final cpy b;
    public final cpy c;
    public final pr4 d;
    public final pr4 e;
    public final int f;

    public gab(String str, cpy cpyVar, cpy cpyVar2, pr4 pr4Var, pr4 pr4Var2, int i) {
        this.a = str;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = pr4Var;
        this.e = pr4Var2;
        this.f = i;
    }

    @Override // defpackage.kab
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gab)) {
            return false;
        }
        gab gabVar = (gab) obj;
        return this.a.equals(gabVar.a) && this.b.equals(gabVar.b) && this.c.equals(gabVar.c) && this.d.equals(gabVar.d) && this.e.equals(gabVar.e) && this.f == gabVar.f;
    }

    @Override // defpackage.kab
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + rr4.b(this.c, rr4.b(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RangeSlider(sectionId=" + this.a + ", title=" + this.b + ", rangeLabel=" + this.c + ", currentRange=" + this.d + ", valueRange=" + this.e + ", steps=" + this.f + ")";
    }
}
