package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qiw {
    public final String a;
    public final sc30 b;
    public final String c;
    public final sc30 d;
    public final String e;
    public final String f;
    public final String g;

    public qiw(String str, sc30 sc30Var, String str2, sc30 sc30Var2, String str3, String str4, String str5) {
        str3.getClass();
        this.a = str;
        this.b = sc30Var;
        this.c = str2;
        this.d = sc30Var2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX WARN: Code duplicated, block: B:25:0x0037  */
    /* JADX WARN: Code duplicated, block: B:41:0x0063  */
    /* JADX WARN: Code duplicated, block: B:51:0x0079  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qiw)) {
            return false;
        }
        qiw qiwVar = (qiw) obj;
        String str = qiwVar.a;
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
        if (!zEquals || !Intrinsics.f(this.b, qiwVar.b)) {
            return false;
        }
        String str3 = qiwVar.c;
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
        if (!zEquals2 || !Intrinsics.f(this.d, qiwVar.d) || !Intrinsics.f(this.e, qiwVar.e)) {
            return false;
        }
        String str5 = qiwVar.f;
        String str6 = this.f;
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
        if (!zEquals3) {
            return false;
        }
        String str7 = qiwVar.g;
        String str8 = this.g;
        if (str8 == null) {
            if (str7 == null) {
                zEquals4 = true;
            } else {
                zEquals4 = false;
            }
        } else if (str7 == null) {
            zEquals4 = false;
        } else {
            zEquals4 = str8.equals(str7);
        }
        return zEquals4;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        sc30 sc30Var = this.b;
        int iHashCode2 = (iHashCode + (sc30Var == null ? 0 : sc30Var.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        sc30 sc30Var2 = this.d;
        int iA = fbu.a((iHashCode3 + (sc30Var2 == null ? 0 : sc30Var2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode4 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String strY = str == null ? "null" : zti.Y(str);
        String str2 = this.c;
        String strY2 = str2 == null ? "null" : zti.Y(str2);
        String strY3 = zti.Y(this.e);
        String str3 = this.f;
        String strY4 = str3 == null ? "null" : zti.Y(str3);
        String str4 = this.g;
        String strY5 = str4 != null ? zti.Y(str4) : "null";
        StringBuilder sb = new StringBuilder("SlideTheme(backgroundColor=");
        sb.append(strY);
        sb.append(", backgroundImage=");
        sb.append(this.b);
        sb.append(", cardColor=");
        sb.append(strY2);
        sb.append(", cardImage=");
        sb.append(this.d);
        sb.append(", textColor=");
        rr4.B(sb, strY3, ", textColorSecondary=", strY4, ", accentColor=");
        return u.p(sb, strY5, ")");
    }
}
