package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rsf {
    public final String a;
    public final String b;
    public final LocalDate c;
    public final LocalTime d;
    public final ZoneId e;
    public final String f;
    public final tfg g;
    public final int h;

    public rsf(String str, String str2, LocalDate localDate, LocalTime localTime, ZoneId zoneId, String str3, tfg tfgVar, int i) {
        str.getClass();
        str2.getClass();
        localDate.getClass();
        localTime.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = localDate;
        this.d = localTime;
        this.e = zoneId;
        this.f = str3;
        this.g = tfgVar;
        this.h = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rsf)) {
            return false;
        }
        rsf rsfVar = (rsf) obj;
        return Intrinsics.f(this.a, rsfVar.a) && Intrinsics.f(this.b, rsfVar.b) && Intrinsics.f(this.c, rsfVar.c) && Intrinsics.f(this.d, rsfVar.d) && this.e.equals(rsfVar.e) && Intrinsics.f(this.f, rsfVar.f) && this.g.equals(rsfVar.g) && this.h == rsfVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + fbu.b(fbu.a((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31, 31, this.f), 31, this.g.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HikeTogetherEventRowViewState(id=", psf.a(this.a), ", title=", this.b, ", scheduledDate=");
        sbW.append(this.c);
        sbW.append(", scheduledTime=");
        sbW.append(this.d);
        sbW.append(", zoneId=");
        sbW.append(this.e);
        sbW.append(", thumbnailUrl=");
        sbW.append(this.f);
        sbW.append(", attendeeAvatars=");
        sbW.append(this.g);
        sbW.append(", attendeeCount=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
