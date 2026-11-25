package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nli implements qli {
    public final apy a;
    public final zoy b;
    public final apy c;
    public final tfg d;

    public nli(apy apyVar, zoy zoyVar, apy apyVar2, tfg tfgVar) {
        this.a = apyVar;
        this.b = zoyVar;
        this.c = apyVar2;
        this.d = tfgVar;
    }

    @Override // defpackage.qli
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.sli
    public final String b() {
        return "recently-viewed";
    }

    @Override // defpackage.qli
    public final cpy c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nli)) {
            return false;
        }
        nli nliVar = (nli) obj;
        return this.a.equals(nliVar.a) && this.b.equals(nliVar.b) && this.c.equals(nliVar.c) && this.d.equals(nliVar.d);
    }

    @Override // defpackage.qli
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return this.d.b.hashCode() + cy3.b((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31, 31, this.c.a);
    }

    public final String toString() {
        return "RecentlyViewedTile(title=" + this.a + ", subtitle=" + this.b + ", imageContentDescription=" + this.c + ", trails=" + this.d + ")";
    }
}
