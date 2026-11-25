package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c40 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public c40(long j, String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof c40) {
                c40 c40Var = (c40) obj;
                String str = c40Var.a;
                String str2 = this.a;
                if (str2 == null) {
                    if (str == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (str == null) {
                    zEquals = false;
                } else {
                    zEquals = str2.equals(str);
                }
                if (zEquals && this.b.equals(c40Var.b) && this.c == c40Var.c && this.d == c40Var.d) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.a;
        return Long.hashCode(this.d) + d6e.a(this.c, fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31);
    }

    public final String toString() {
        String str = this.a;
        return rr4.r(rr4.w("BasicInfo(description=", str == null ? "null" : d6e.B("Description(value=", str, ")"), ", name=", d6e.B("Name(value=", this.b, ")"), ", photoCount="), d6e.h(this.c, "PhotoCount(value=", ")"), ", profilePhotoId=", d6e.j(this.d, "ProfilePhotoId(value=", ")"), ")");
    }
}
