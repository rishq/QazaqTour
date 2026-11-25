package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ti9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public ti9(int i, String str, String str2, String str3, String str4, boolean z) {
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        z = (i & 32) != 0 ? false : z;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    /* JADX WARN: Code duplicated, block: B:35:0x004e  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ti9) {
            ti9 ti9Var = (ti9) obj;
            if (this.a.equals(ti9Var.a)) {
                String str = ti9Var.b;
                String str2 = this.b;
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
                    String str3 = ti9Var.c;
                    String str4 = this.c;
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
                    if (zEquals2) {
                        String str5 = ti9Var.d;
                        String str6 = this.d;
                        if (str6 == null) {
                            if (str5 == null) {
                                zEquals3 = true;
                            } else {
                                zEquals3 = false;
                            }
                        } else if (str5 == null) {
                            zEquals3 = false;
                        } else {
                            zEquals3 = str6.equals(str5);
                        }
                        if (zEquals3 && this.e == ti9Var.e) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 961;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Boolean.hashCode(false) + jg3.b((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        String strA = bj9.a(this.a);
        String str = this.b;
        String strA2 = str == null ? "null" : bj9.a(str);
        String str2 = this.c;
        String strB = str2 == null ? "null" : d6e.B("DisplayIconKey(value=", str2, ")");
        String str3 = this.d;
        String strB2 = str3 != null ? d6e.B("DisplayImageKey(value=", str3, ")") : "null";
        StringBuilder sbW = rr4.w("DisplayConfig(titleKey=", strA, ", subtitleKey=", strA2, ", headerKey=null, iconKey=");
        rr4.B(sbW, strB, ", imageKey=", strB2, ", showInfoIcon=");
        return u.m(", showBetaBadge=false)", sbW, this.e);
    }
}
