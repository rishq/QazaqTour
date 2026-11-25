package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y70 {
    public final int a;
    public final String b;
    public final r70 c;
    public final String d;
    public final String e;
    public final String f;
    public final x70 g;
    public final String h;
    public final String i;
    public final String j;

    public y70(int i, String str, r70 r70Var, String str2, String str3, String str4, x70 x70Var, String str5, String str6, String str7) {
        d6e.z(str, str2, str3, str4);
        this.a = i;
        this.b = str;
        this.c = r70Var;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = x70Var;
        this.h = str5;
        this.i = str6;
        this.j = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) obj;
        return this.a == y70Var.a && Intrinsics.f(this.b, y70Var.b) && this.c.equals(y70Var.c) && Intrinsics.f(this.d, y70Var.d) && Intrinsics.f(this.e, y70Var.e) && Intrinsics.f(this.f, y70Var.f) && this.g.equals(y70Var.g) && this.h.equals(y70Var.h) && this.i.equals(y70Var.i) && this.j.equals(y70Var.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + fbu.a(fbu.a((this.g.hashCode() + fbu.a(fbu.a(fbu.a((this.c.hashCode() + fbu.a(Integer.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h), 31, this.i);
    }

    public final String toString() {
        String strH = d6e.h(this.a, "AlertId(alertId=", ")");
        String strB = d6e.B("Type(alertType=", this.b, ")");
        String strB2 = d6e.B("Title(title=", this.d, ")");
        String strB3 = d6e.B("ShortName(shortName=", this.e, ")");
        String strB4 = d6e.B("Content(content=", this.f, ")");
        String strG = cm60.G(this.h);
        String strG2 = cm60.G(this.i);
        String strG3 = cm60.G(this.j);
        StringBuilder sbW = rr4.w("TrailAlert(id=", strH, ", type=", strB, ", alertStatus=");
        sbW.append(this.c);
        sbW.append(", title=");
        sbW.append(strB2);
        sbW.append(", shortName=");
        rr4.B(sbW, strB3, ", content=", strB4, ", alertType=");
        sbW.append(this.g);
        sbW.append(", startDate=");
        sbW.append(strG);
        sbW.append(", endDate=");
        return rr4.r(sbW, strG2, ", updatedAt=", strG3, ")");
    }
}
