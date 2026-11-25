package defpackage;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qy20 {
    public final long a;
    public final ArrayList b;
    public final int c;
    public final String d;
    public final py20 e;
    public final ub10 f;
    public final ub10 g;
    public final ub10 h;
    public final ZonedDateTime i;
    public final ZonedDateTime j;
    public final wx20 k;
    public final long l;
    public final Integer m;

    public qy20(long j, ArrayList arrayList, int i, String str, py20 py20Var, ub10 ub10Var, ub10 ub10Var2, ub10 ub10Var3, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, wx20 wx20Var, long j2, Integer num) {
        str.getClass();
        py20Var.getClass();
        this.a = j;
        this.b = arrayList;
        this.c = i;
        this.d = str;
        this.e = py20Var;
        this.f = ub10Var;
        this.g = ub10Var2;
        this.h = ub10Var3;
        this.i = zonedDateTime;
        this.j = zonedDateTime2;
        this.k = wx20Var;
        this.l = j2;
        this.m = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy20)) {
            return false;
        }
        qy20 qy20Var = (qy20) obj;
        return this.a == qy20Var.a && this.b.equals(qy20Var.b) && this.c == qy20Var.c && Intrinsics.f(this.d, qy20Var.d) && this.e == qy20Var.e && this.f.equals(qy20Var.f) && this.g.equals(qy20Var.g) && Intrinsics.f(this.h, qy20Var.h) && Intrinsics.f(this.i, qy20Var.i) && Intrinsics.f(this.j, qy20Var.j) && Intrinsics.f(this.k, qy20Var.k) && this.l == qy20Var.l && Intrinsics.f(this.m, qy20Var.m);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + fbu.a(d6e.a(this.c, jwo.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d)) * 31)) * 31)) * 31;
        ub10 ub10Var = this.h;
        int iHashCode2 = (iHashCode + (ub10Var == null ? 0 : ub10Var.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.i;
        int iHashCode3 = (iHashCode2 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.j;
        int iHashCode4 = (iHashCode3 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        wx20 wx20Var = this.k;
        int iB = u.b((iHashCode4 + (wx20Var == null ? 0 : wx20Var.hashCode())) * 31, 31, this.l);
        Integer num = this.m;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "TrailId(value=", ")");
        String strA = jy20.a(this.c);
        StringBuilder sb = new StringBuilder("WeatherOverview(trailId=");
        sb.append(strJ);
        sb.append(", dailySummaries=");
        sb.append(this.b);
        sb.append(", iconCode=");
        rr4.B(sb, strA, ", summary=", this.d, ", backgroundTheme=");
        sb.append(this.e);
        sb.append(", highTemperature=");
        sb.append(this.f);
        sb.append(", lowTemperature=");
        sb.append(this.g);
        sb.append(", currentTemperature=");
        sb.append(this.h);
        sb.append(", sunriseTime=");
        sb.append(this.i);
        sb.append(", sunsetTime=");
        sb.append(this.j);
        sb.append(", alert=");
        sb.append(this.k);
        sb.append(", utcOffsetSeconds=");
        sb.append(this.l);
        sb.append(", chanceOfPrecipitation=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
