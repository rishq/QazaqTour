package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ksf implements lsf {
    public final String a;
    public final htf b;
    public final LocalDate c;
    public final LocalTime d;
    public final ZoneId e;
    public final String f;
    public final boolean g;
    public final tfg h;
    public final erf i;
    public final duf j;

    public ksf(String str, htf htfVar, LocalDate localDate, LocalTime localTime, ZoneId zoneId, String str2, boolean z, tfg tfgVar, erf erfVar, duf dufVar) {
        str.getClass();
        htfVar.getClass();
        localDate.getClass();
        localTime.getClass();
        this.a = str;
        this.b = htfVar;
        this.c = localDate;
        this.d = localTime;
        this.e = zoneId;
        this.f = str2;
        this.g = z;
        this.h = tfgVar;
        this.i = erfVar;
        this.j = dufVar;
    }

    public static ksf a(ksf ksfVar, boolean z, duf dufVar, int i) {
        String str = ksfVar.a;
        htf htfVar = ksfVar.b;
        LocalDate localDate = ksfVar.c;
        LocalTime localTime = ksfVar.d;
        ZoneId zoneId = ksfVar.e;
        String str2 = ksfVar.f;
        if ((i & 64) != 0) {
            z = ksfVar.g;
        }
        boolean z2 = z;
        tfg tfgVar = ksfVar.h;
        erf erfVar = ksfVar.i;
        if ((i & 512) != 0) {
            dufVar = ksfVar.j;
        }
        str.getClass();
        htfVar.getClass();
        localDate.getClass();
        localTime.getClass();
        return new ksf(str, htfVar, localDate, localTime, zoneId, str2, z2, tfgVar, erfVar, dufVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksf)) {
            return false;
        }
        ksf ksfVar = (ksf) obj;
        return Intrinsics.f(this.a, ksfVar.a) && Intrinsics.f(this.b, ksfVar.b) && Intrinsics.f(this.c, ksfVar.c) && Intrinsics.f(this.d, ksfVar.d) && this.e.equals(ksfVar.e) && Intrinsics.f(this.f, ksfVar.f) && this.g == ksfVar.g && this.h.equals(ksfVar.h) && this.i == ksfVar.i && this.j.equals(ksfVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f;
        int iB = fbu.b(jg3.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31, this.h.b);
        erf erfVar = this.i;
        return this.j.hashCode() + ((iB + (erfVar != null ? erfVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Ready(title=" + this.a + ", map=" + this.b + ", scheduledDate=" + this.c + ", scheduledTime=" + this.d + ", zoneId=" + this.e + ", notes=" + this.f + ", isUpdating=" + this.g + ", attendees=" + this.h + ", bottomAction=" + this.i + ", toast=" + this.j + ")";
    }
}
