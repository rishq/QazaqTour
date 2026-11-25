package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cgc {
    public final String a;
    public final String b;
    public final vie c;

    public cgc(vie vieVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vieVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX WARN: Code duplicated, block: B:22:0x002c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this != obj) {
            if (obj instanceof cgc) {
                cgc cgcVar = (cgc) obj;
                String str = cgcVar.a;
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
                if (zEquals) {
                    String str3 = cgcVar.b;
                    String str4 = this.b;
                    if (str4 == null) {
                        if (str3 == null) {
                            zEquals2 = true;
                        } else {
                            zEquals2 = false;
                        }
                    } else if (str3 == null) {
                        zEquals2 = false;
                    } else {
                        zEquals2 = str4.equals(str3);
                    }
                    if (zEquals2 && this.c.equals(cgcVar.c)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String strB = str == null ? "null" : d6e.B("Name(value=", str, ")");
        String str2 = this.b;
        StringBuilder sbW = rr4.w("FeatureData(name=", strB, ", category=", str2 != null ? d6e.B("Category(value=", str2, ")") : "null", ", coordinate=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
