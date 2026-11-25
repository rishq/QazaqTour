package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jdr extends p2j {
    public final String c;
    public final String d;
    public final String e;

    public jdr(String str, String str2, String str3) {
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jdr)) {
            return false;
        }
        jdr jdrVar = (jdr) obj;
        return this.c.equals(jdrVar.c) && this.d.equals(jdrVar.d) && this.e.equals(jdrVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(this.c.hashCode() * 31, 31, this.d);
    }

    public final String toString() {
        return u.p(rr4.w("Buildable(userCity=", this.c, ", userRegion=", this.d, ", userCountry="), this.e, ")");
    }
}
