package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hs6 implements is6 {
    public final osf a;
    public final yhz b;
    public final ZoneId c;
    public final String d;
    public final LocalDate e;
    public final LocalTime f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public hs6(osf osfVar, yhz yhzVar, ZoneId zoneId, String str, LocalDate localDate, LocalTime localTime, String str2, boolean z) {
        zoneId.getClass();
        str.getClass();
        localDate.getClass();
        localTime.getClass();
        this.a = osfVar;
        this.b = yhzVar;
        this.c = zoneId;
        this.d = str;
        this.e = localDate;
        this.f = localTime;
        this.g = str2;
        this.h = z;
        this.i = (StringsKt.T(str) || z) ? false : true;
    }

    public static hs6 a(hs6 hs6Var, String str, LocalDate localDate, LocalTime localTime, String str2, boolean z, int i) {
        osf osfVar = hs6Var.a;
        yhz yhzVar = hs6Var.b;
        ZoneId zoneId = hs6Var.c;
        if ((i & 8) != 0) {
            str = hs6Var.d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            localDate = hs6Var.e;
        }
        LocalDate localDate2 = localDate;
        if ((i & 32) != 0) {
            localTime = hs6Var.f;
        }
        LocalTime localTime2 = localTime;
        if ((i & 64) != 0) {
            str2 = hs6Var.g;
        }
        String str4 = str2;
        if ((i & 128) != 0) {
            z = hs6Var.h;
        }
        hs6Var.getClass();
        osfVar.getClass();
        zoneId.getClass();
        str3.getClass();
        localDate2.getClass();
        localTime2.getClass();
        str4.getClass();
        return new hs6(osfVar, yhzVar, zoneId, str3, localDate2, localTime2, str4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs6)) {
            return false;
        }
        hs6 hs6Var = (hs6) obj;
        return Intrinsics.f(this.a, hs6Var.a) && Intrinsics.f(this.b, hs6Var.b) && Intrinsics.f(this.c, hs6Var.c) && Intrinsics.f(this.d, hs6Var.d) && Intrinsics.f(this.e, hs6Var.e) && Intrinsics.f(this.f, hs6Var.f) && Intrinsics.f(this.g, hs6Var.g) && this.h == hs6Var.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        yhz yhzVar = this.b;
        return Boolean.hashCode(this.h) + fbu.a((this.f.hashCode() + ((this.e.hashCode() + fbu.a((this.c.hashCode() + ((iHashCode + (yhzVar == null ? 0 : yhzVar.hashCode())) * 31)) * 31, 31, this.d)) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        return "Ready(target=" + this.a + ", trailCard=" + this.b + ", zoneId=" + this.c + ", title=" + this.d + ", date=" + this.e + ", time=" + this.f + ", notes=" + this.g + ", isSubmitting=" + this.h + ")";
    }
}
