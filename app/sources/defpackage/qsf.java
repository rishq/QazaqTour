package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qsf {
    public final String a;
    public final ctf b;
    public final LocalDate c;
    public final LocalTime d;
    public final ZoneId e;
    public final String f;

    public qsf(String str, ctf ctfVar, LocalDate localDate, LocalTime localTime, ZoneId zoneId, String str2) {
        str.getClass();
        ctfVar.getClass();
        localDate.getClass();
        localTime.getClass();
        zoneId.getClass();
        this.a = str;
        this.b = ctfVar;
        this.c = localDate;
        this.d = localTime;
        this.e = zoneId;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsf)) {
            return false;
        }
        qsf qsfVar = (qsf) obj;
        return Intrinsics.f(this.a, qsfVar.a) && Intrinsics.f(this.b, qsfVar.b) && Intrinsics.f(this.c, qsfVar.c) && Intrinsics.f(this.d, qsfVar.d) && Intrinsics.f(this.e, qsfVar.e) && Intrinsics.f(this.f, qsfVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "HikeTogetherEventInput(title=" + this.a + ", map=" + this.b + ", scheduledDate=" + this.c + ", scheduledTime=" + this.d + ", zoneId=" + this.e + ", notes=" + this.f + ")";
    }
}
