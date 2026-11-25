package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j7x {
    public final l80 a;
    public final r60 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public j7x(t60 t60Var) {
        t60Var.getClass();
        l80 l80Var = t60Var.l.b;
        s60 s60Var = t60Var.c;
        r60 r60Var = s60Var.g;
        String str = s60Var.e;
        String str2 = s60Var.a;
        String str3 = s60Var.b;
        String str4 = t60Var.d.a;
        this.a = l80Var;
        this.b = r60Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Code duplicated, block: B:38:0x005c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this != obj) {
            if (obj instanceof j7x) {
                j7x j7xVar = (j7x) obj;
                if (this.a.equals(j7xVar.a) && Intrinsics.f(this.b, j7xVar.b)) {
                    String str = j7xVar.c;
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
                    if (zEquals) {
                        String str3 = j7xVar.d;
                        String str4 = this.d;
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
                            String str5 = j7xVar.e;
                            String str6 = this.e;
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
                            if (zEquals3 && this.f.equals(j7xVar.f)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        r60 r60Var = this.b;
        int iHashCode2 = (iHashCode + (r60Var == null ? 0 : r60Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.f.hashCode() + ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.c;
        String strB = str == null ? "null" : d6e.B("Overview(overview=", str, ")");
        String str2 = this.d;
        String strB2 = str2 == null ? "null" : d6e.B("Description(description=", str2, ")");
        String str3 = this.e;
        String strB3 = str3 != null ? d6e.B("DescriptionHtml(descriptionHtml=", str3, ")") : "null";
        String strB4 = d6e.B("ExtendedInfoDescription(description=", this.f, ")");
        StringBuilder sb = new StringBuilder("StatsAndDescriptionWrapper(geoStats=");
        sb.append(this.a);
        sb.append(", routeType=");
        sb.append(this.b);
        sb.append(", programmaticOverview=");
        rr4.B(sb, strB, ", curatedDescription=", strB2, ", descriptionHtml=");
        return rr4.r(sb, strB3, ", descriptionWithoutAlerts=", strB4, ")");
    }
}
