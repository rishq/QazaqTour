package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tbf {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public tbf(String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tbf)) {
            return false;
        }
        tbf tbfVar = (tbf) obj;
        return this.a.equals(tbfVar.a) && this.b == tbfVar.b && this.c.equals(tbfVar.c) && this.d.equals(tbfVar.d) && this.e.equals(tbfVar.e) && this.f.equals(tbfVar.f) && this.g.equals(tbfVar.g) && this.h.equals(tbfVar.h) && this.i.equals(tbfVar.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        String strB = d6e.B("SearchObjectId(value=", this.a, ")");
        String strJ = d6e.j(this.b, "Id(value=", ")");
        String strB2 = d6e.B("Slug(value=", this.c, ")");
        String strB3 = d6e.B("Topic(value=", this.d, ")");
        String strB4 = d6e.B("Name(value=", this.e, ")");
        String strB5 = d6e.B("NameWithFormatting(value=", this.f, ")");
        String strB6 = d6e.B("BackgroundColor(value=", this.g, ")");
        String strB7 = d6e.B("PhotoUrl(value=", this.h, ")");
        String strB8 = d6e.B("SearchResultType(value=", this.i, ")");
        StringBuilder sbW = rr4.w("GuideSearchResultModel(objectId=", strB, ", id=", strJ, ", slug=");
        rr4.B(sbW, strB2, ", topic=", strB3, ", name=");
        rr4.B(sbW, strB4, ", nameWithFormatting=", strB5, ", backgroundColor=");
        rr4.B(sbW, strB6, ", photoUrl=", strB7, ", type=");
        return u.p(sbW, strB8, ")");
    }
}
