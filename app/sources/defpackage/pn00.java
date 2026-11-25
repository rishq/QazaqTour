package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pn00 {
    public static final on00 Companion = new on00();
    public static final xvh[] j = {null, null, myh.a(f2i.PUBLICATION, new wi00(9)), null, null, null, null, null, null};
    public final int a;
    public final String b;
    public final nn00 c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;

    public /* synthetic */ pn00(int i, int i2, String str, nn00 nn00Var, int i3, int i4, String str2, String str3, Integer num, Integer num2) {
        if (123 != (i & 123)) {
            waj.j0(i, 123, mn00.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = nn00Var;
        }
        this.d = i3;
        this.e = i4;
        this.f = str2;
        this.g = str3;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn00)) {
            return false;
        }
        pn00 pn00Var = (pn00) obj;
        return this.a == pn00Var.a && Intrinsics.f(this.b, pn00Var.b) && this.c == pn00Var.c && this.d == pn00Var.d && this.e == pn00Var.e && Intrinsics.f(this.f, pn00Var.f) && Intrinsics.f(this.g, pn00Var.g) && Intrinsics.f(this.h, pn00Var.h) && Intrinsics.f(this.i, pn00Var.i);
    }

    public final int hashCode() {
        int iA = fbu.a(Integer.hashCode(this.a) * 31, 31, this.b);
        nn00 nn00Var = this.c;
        int iA2 = d6e.a(this.e, d6e.a(this.d, (iA + (nn00Var == null ? 0 : nn00Var.hashCode())) * 31, 31), 31);
        String str = this.f;
        int iHashCode = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "Overview(iconCode=", ", summary=", this.b, ", backgroundTheme=");
        sbM.append(this.c);
        sbM.append(", highTemperature=");
        sbM.append(this.d);
        sbM.append(", lowTemperature=");
        jwo.n(this.e, ", sunriseTime=", this.f, ", sunsetTime=", sbM);
        h18.u(sbM, this.g, ", currentTemperature=", this.h, ", chanceOfPrecipitation=");
        return jwo.l(sbM, this.i, ")");
    }
}
