package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l6q {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final int g;

    public l6q(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = z2;
        this.g = doy.c(z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6q)) {
            return false;
        }
        l6q l6qVar = (l6q) obj;
        return this.a.equals(l6qVar.a) && this.b.equals(l6qVar.b) && this.c.equals(l6qVar.c) && this.d == l6qVar.d && this.e.equals(l6qVar.e) && this.f == l6qVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + fbu.a(jg3.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PhotoDetailsBindingModel(userImageUrl=", this.a, ", userName=", this.b, ", date=");
        hza.j(this.c, ", showProBadge=", ", description=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", showDescription=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
