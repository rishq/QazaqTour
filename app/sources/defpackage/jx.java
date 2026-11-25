package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jx {
    public final ix a;
    public final String b;
    public final String c;

    public jx(ix ixVar, String str, String str2) {
        this.a = ixVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx)) {
            return false;
        }
        jx jxVar = (jx) obj;
        return this.a == jxVar.a && this.b.equals(jxVar.b) && this.c.equals(jxVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strB = d6e.B("Heading(value=", this.b, ")");
        String strS = thj.S(this.c);
        StringBuilder sb = new StringBuilder("AlertBanner(type=");
        sb.append(this.a);
        sb.append(", heading=");
        sb.append(strB);
        sb.append(", subHeading=");
        return u.p(sb, strS, ")");
    }
}
