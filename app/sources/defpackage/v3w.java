package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v3w {
    public final String a;
    public final String b;
    public final String c;

    public v3w(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof v3w) {
                v3w v3wVar = (v3w) obj;
                if (this.a.equals(v3wVar.a) && this.b.equals(v3wVar.b)) {
                    String str = v3wVar.c;
                    String str2 = this.c;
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
                    if (!zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strB = d6e.B("DisplayText(value=", this.a, ")");
        String strB2 = d6e.B("Link(value=", this.b, ")");
        String str = this.c;
        return u.p(rr4.w("ShareableLink(displayText=", strB, ", link=", strB2, ", imageUrl="), str == null ? "null" : d6e.B("ImageUrl(value=", str, ")"), ")");
    }
}
