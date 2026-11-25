package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vff {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public vff(long j, String str, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vff)) {
            return false;
        }
        vff vffVar = (vff) obj;
        return u9f.a(this.a, vffVar.a) && this.b.equals(vffVar.b) && this.c.equals(vffVar.c) && this.d.equals(vffVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("FeaturedGuideCardViewState(id=", u9f.b(this.a), ", photoUrl=", nw4.K(this.b), ", backgroundColorHex="), this.c, ", guideTitle=", this.d, ")");
    }
}
