package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d58 {
    public final ZonedDateTime a;
    public final String b;
    public final String c;
    public final double d;
    public final double e;
    public final mc4 f;
    public final ZonedDateTime g;
    public final ZonedDateTime h;
    public final int i;
    public final byq j;
    public final String k;
    public final yx20 l;

    public d58(ZonedDateTime zonedDateTime, String str, String str2, double d, double d2, mc4 mc4Var, ZonedDateTime zonedDateTime2, ZonedDateTime zonedDateTime3, int i, byq byqVar, String str3, yx20 yx20Var) {
        zonedDateTime.getClass();
        byqVar.getClass();
        yx20Var.getClass();
        this.a = zonedDateTime;
        this.b = str;
        this.c = str2;
        this.d = d;
        this.e = d2;
        this.f = mc4Var;
        this.g = zonedDateTime2;
        this.h = zonedDateTime3;
        this.i = i;
        this.j = byqVar;
        this.k = str3;
        this.l = yx20Var;
    }

    public final ZonedDateTime a() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d58) {
            d58 d58Var = (d58) obj;
            if (Intrinsics.f(this.a, d58Var.a) && this.b.equals(d58Var.b) && this.c.equals(d58Var.c) && Double.compare(this.d, d58Var.d) == 0 && Double.compare(this.e, d58Var.e) == 0 && Intrinsics.f(this.f, d58Var.f) && Intrinsics.f(this.g, d58Var.g) && Intrinsics.f(this.h, d58Var.h) && this.i == d58Var.i && this.j == d58Var.j && this.k.equals(d58Var.k) && this.l == d58Var.l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31);
        mc4 mc4Var = this.f;
        int iHashCode = (iA + (mc4Var == null ? 0 : Double.hashCode(mc4Var.a))) * 31;
        ZonedDateTime zonedDateTime = this.g;
        int iHashCode2 = (iHashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.h;
        return this.l.hashCode() + fbu.a((this.j.hashCode() + d6e.a(this.i, (iHashCode2 + (zonedDateTime2 != null ? zonedDateTime2.hashCode() : 0)) * 31, 31)) * 31, 31, this.k);
    }

    public final String toString() {
        String strB = d6e.B("WeatherIconCode(value=", this.c, ")");
        String strE = mc4.e(this.d);
        String strE2 = mc4.e(this.e);
        StringBuilder sb = new StringBuilder("DailyWeatherItem(date=");
        sb.append(this.a);
        sb.append(", dayOfTheWeek=");
        sb.append(this.b);
        sb.append(", iconCode=");
        rr4.B(sb, strB, ", maxTemperature=", strE, ", minTemperature=");
        sb.append(strE2);
        sb.append(", currentTemperature=");
        sb.append(this.f);
        sb.append(", sunriseTime=");
        sb.append(this.g);
        sb.append(", sunsetTime=");
        sb.append(this.h);
        sb.append(", precipitationChance=");
        sb.append(this.i);
        sb.append(", precipitationType=");
        sb.append(this.j);
        sb.append(", weatherText=");
        sb.append(this.k);
        sb.append(", backgroundTheme=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
