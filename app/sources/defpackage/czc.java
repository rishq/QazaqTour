package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class czc implements dzc {
    public final int a;
    public final apy b;
    public final apy c;
    public final boolean d;
    public final u8g e;
    public final u8g f;

    public czc(int i, apy apyVar, apy apyVar2, boolean z) {
        this.a = i;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = z;
        t8g t8gVar = t8g.a;
        this.e = t8gVar;
        this.f = t8gVar;
    }

    @Override // defpackage.dzc
    public final cpy a() {
        return this.c;
    }

    @Override // defpackage.dzc
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.dzc
    public final u8g c() {
        return this.f;
    }

    @Override // defpackage.dzc
    public final u8g d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czc)) {
            return false;
        }
        czc czcVar = (czc) obj;
        return this.a == czcVar.a && this.b.equals(czcVar.b) && this.c.equals(czcVar.c) && this.d == czcVar.d && this.e.equals(czcVar.e) && this.f.equals(czcVar.f);
    }

    @Override // defpackage.dzc
    public final cpy getLabel() {
        return this.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + jg3.b(cy3.b(cy3.b(Integer.hashCode(this.a) * 31, 31, this.b.a), 31, this.c.a), 31, this.d)) * 31);
    }

    public final String toString() {
        return "SearchCategory(index=" + this.a + ", label=" + this.b + ", onClickLabel=" + this.c + ", selected=" + this.d + ", startIconResource=" + this.e + ", endIconResource=" + this.f + ")";
    }
}
