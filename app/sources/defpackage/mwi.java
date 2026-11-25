package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mwi implements s63 {
    public final boolean a;
    public final String b;
    public final ZonedDateTime c;
    public final boolean d;
    public final Integer e;
    public final wu9 f;
    public final boolean g;
    public final boolean h;
    public i1r i;
    public final ZonedDateTime j;
    public final int k;
    public final int l;
    public final String m;
    public final ZonedDateTime n;
    public final String o;
    public final String p;

    public mwi(boolean z, String str, ZonedDateTime zonedDateTime, boolean z2, Integer num, wu9 wu9Var, boolean z3, boolean z4, i1r i1rVar) {
        String str2;
        String str3;
        i1rVar.getClass();
        this.a = z;
        this.b = str;
        this.c = zonedDateTime;
        this.d = z2;
        this.e = num;
        this.f = wu9Var;
        this.g = z3;
        this.h = z4;
        this.i = i1rVar;
        ZonedDateTime zonedDateTimePlus = ZonedDateTime.now().plus(4L, (TemporalUnit) ChronoUnit.HOURS);
        zonedDateTimePlus.getClass();
        this.j = nwi.a(zonedDateTimePlus);
        this.k = a().getHour();
        this.l = a().getMinute();
        ZonedDateTime zonedDateTimeB = b();
        String strQ = null;
        this.m = (zonedDateTimeB == null || (str3 = zonedDateTimeB.format(nwi.b)) == null) ? null : c.q(c.q(str3, "AM", "am", false), "PM", "pm", false);
        ZonedDateTime zonedDateTimeB2 = b();
        if (zonedDateTimeB2 == null) {
            if (wu9Var != null) {
                ZonedDateTime zonedDateTimePlus2 = ZonedDateTime.now().plus(wu9.q(wu9Var.b, cv9.MINUTES), (TemporalUnit) ChronoUnit.MINUTES);
                zonedDateTimePlus2.getClass();
                zonedDateTimeB2 = nwi.a(zonedDateTimePlus2);
            } else {
                zonedDateTimeB2 = null;
            }
            if (zonedDateTimeB2 == null) {
                zonedDateTimeB2 = ZonedDateTime.now();
                zonedDateTimeB2.getClass();
            }
        }
        this.n = zonedDateTimeB2;
        String str4 = zonedDateTimeB2.format(nwi.a);
        str4.getClass();
        this.o = str4;
        if (zonedDateTime != null && (str2 = zonedDateTime.format(nwi.b)) != null) {
            strQ = c.q(c.q(str2, "AM", "am", false), "PM", "pm", false);
        }
        this.p = strQ;
    }

    public final ZonedDateTime a() {
        ZonedDateTime zonedDateTimeA;
        ZonedDateTime zonedDateTimeB = b();
        if (zonedDateTimeB != null) {
            if (zonedDateTimeB.isBefore(ZonedDateTime.now())) {
                zonedDateTimeB = ZonedDateTime.now().plus(30L, (TemporalUnit) ChronoUnit.MINUTES);
            }
            if (zonedDateTimeB != null) {
                return zonedDateTimeB;
            }
        }
        wu9 wu9Var = this.f;
        if (wu9Var != null) {
            ZonedDateTime zonedDateTimePlus = ZonedDateTime.now().plus(wu9.q(wu9Var.b, cv9.MINUTES), (TemporalUnit) ChronoUnit.MINUTES);
            zonedDateTimePlus.getClass();
            zonedDateTimeA = nwi.a(zonedDateTimePlus);
        } else {
            zonedDateTimeA = null;
        }
        return zonedDateTimeA == null ? this.j : zonedDateTimeA;
    }

    public final ZonedDateTime b() {
        String str = this.b;
        if (str != null) {
            return Instant.parse(str).atZone(ZoneId.systemDefault());
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwi)) {
            return false;
        }
        mwi mwiVar = (mwi) obj;
        return this.a == mwiVar.a && Intrinsics.f(this.b, mwiVar.b) && Intrinsics.f(this.c, mwiVar.c) && this.d == mwiVar.d && Intrinsics.f(this.e, mwiVar.e) && Intrinsics.f(this.f, mwiVar.f) && this.g == mwiVar.g && this.h == mwiVar.h && this.i == mwiVar.i;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.c;
        int iB = jg3.b((iHashCode2 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31, 31, this.d);
        Integer num = this.e;
        int iHashCode3 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        wu9 wu9Var = this.f;
        return this.i.hashCode() + jg3.b(jg3.b((iHashCode3 + (wu9Var != null ? Long.hashCode(wu9Var.b) : 0)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        i1r i1rVar = this.i;
        StringBuilder sb = new StringBuilder("LiveShareSettingsState(isShareButtonEnabled=");
        sb.append(this.a);
        sb.append(", isoEndTime=");
        sb.append(this.b);
        sb.append(", sunsetTime=");
        sb.append(this.c);
        sb.append(", showEndTimeUpdateSuccess=");
        sb.append(this.d);
        sb.append(", errorMessageStringRes=");
        sb.append(this.e);
        sb.append(", estimatedEndTime=");
        sb.append(this.f);
        sb.append(", showTurnOffDialog=");
        cy3.r(", isTurnOffLoading=", ", premiumBadge=", sb, this.g, this.h);
        sb.append(i1rVar);
        sb.append(")");
        return sb.toString();
    }
}
