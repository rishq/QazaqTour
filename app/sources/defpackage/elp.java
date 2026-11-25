package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class elp {
    public final long a;
    public final String b;
    public final String c;

    public elp(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof elp) {
            elp elpVar = (elp) obj;
            if (this.a == elpVar.a && this.b.equals(elpVar.b) && this.c.equals(elpVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strW = pjf.W(this.a);
        String strB = d6e.B("CreatedAt(value=", this.b, ")");
        return u.p(rr4.w("ProfilePhoto(id=", strW, ", createdAt=", strB, ", imgUrl="), d6e.B("ImgUrl(value=", this.c, ")"), ")");
    }
}
