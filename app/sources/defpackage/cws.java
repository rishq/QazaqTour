package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cws implements gws {
    public final i1r a;
    public final uoy b;
    public final cpy c;
    public final yvs d;
    public final boolean e;

    public cws(i1r i1rVar, uoy uoyVar, cpy cpyVar, yvs yvsVar, boolean z) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = uoyVar;
        this.c = cpyVar;
        this.d = yvsVar;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cws)) {
            return false;
        }
        cws cwsVar = (cws) obj;
        return this.a == cwsVar.a && this.b.equals(cwsVar.b) && this.c.equals(cwsVar.c) && this.d.equals(cwsVar.d) && this.e == cwsVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + rr4.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleTier(badge=");
        sb.append(this.a);
        sb.append(", headingText=");
        sb.append(this.b);
        sb.append(", subtitleText=");
        sb.append(this.c);
        sb.append(", cta=");
        sb.append(this.d);
        sb.append(", isCtaFullWidth=");
        return u.m(")", sb, this.e);
    }
}
