package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hrf {
    public final String a;
    public final String b;
    public final ctf c;
    public final euf d;
    public final LocalDate e;
    public final LocalTime f;
    public final ZoneId g;
    public final String h;
    public final List i;
    public final int j;

    public hrf(String str, String str2, ctf ctfVar, euf eufVar, LocalDate localDate, LocalTime localTime, ZoneId zoneId, String str3, List list, int i) {
        str.getClass();
        str2.getClass();
        localDate.getClass();
        localTime.getClass();
        this.a = str;
        this.b = str2;
        this.c = ctfVar;
        this.d = eufVar;
        this.e = localDate;
        this.f = localTime;
        this.g = zoneId;
        this.h = str3;
        this.i = list;
        this.j = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hrf)) {
            return false;
        }
        hrf hrfVar = (hrf) obj;
        return Intrinsics.f(this.a, hrfVar.a) && Intrinsics.f(this.b, hrfVar.b) && this.c.equals(hrfVar.c) && this.d.equals(hrfVar.d) && Intrinsics.f(this.e, hrfVar.e) && Intrinsics.f(this.f, hrfVar.f) && this.g.equals(hrfVar.g) && Intrinsics.f(this.h, hrfVar.h) && this.i.equals(hrfVar.i) && this.j == hrfVar.j;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.h;
        return Integer.hashCode(this.j) + fbu.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HikeTogetherEvent(id=", psf.a(this.a), ", title=", this.b, ", map=");
        sbW.append(this.c);
        sbW.append(", owner=");
        sbW.append(this.d);
        sbW.append(", scheduledDate=");
        sbW.append(this.e);
        sbW.append(", scheduledTime=");
        sbW.append(this.f);
        sbW.append(", zoneId=");
        sbW.append(this.g);
        sbW.append(", notes=");
        sbW.append(this.h);
        sbW.append(", attendees=");
        sbW.append(this.i);
        sbW.append(", attendeeCount=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
