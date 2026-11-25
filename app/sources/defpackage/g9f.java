package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g9f {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public g9f(long j, String str, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g9f)) {
            return false;
        }
        g9f g9fVar = (g9f) obj;
        return this.a == g9fVar.a && this.b.equals(g9fVar.b) && this.c.equals(g9fVar.c) && this.d.equals(g9fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "GuideCardListItemViewState(guideId=", ", nameWithFormatting=", this.b);
        rr4.B(sbS, ", photoUrl=", this.c, ", backgroundHexColor=", this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
