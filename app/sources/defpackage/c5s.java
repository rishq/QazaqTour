package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c5s {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;

    public c5s(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5s)) {
            return false;
        }
        c5s c5sVar = (c5s) obj;
        return this.a.equals(c5sVar.a) && this.b == c5sVar.b && this.c.equals(c5sVar.c) && this.d.equals(c5sVar.d) && this.e.equals(c5sVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "Recommendation(title=", this.a, ", guideId=");
        rr4.B(sbT, ", slug=", this.c, ", photoUrl=", this.d);
        return u.q(sbT, ", backgroundColor=", this.e, ")");
    }
}
