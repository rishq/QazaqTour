package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qga {
    public static final pga Companion = new pga();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final ZonedDateTime h;
    public final ZonedDateTime i;
    public final ZonedDateTime j;

    public /* synthetic */ qga(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, ZonedDateTime zonedDateTime3) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, oga.a.getDescriptor());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = zonedDateTime;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = zonedDateTime2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = zonedDateTime3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qga)) {
            return false;
        }
        qga qgaVar = (qga) obj;
        return this.a == qgaVar.a && Intrinsics.f(this.b, qgaVar.b) && Intrinsics.f(this.c, qgaVar.c) && Intrinsics.f(this.d, qgaVar.d) && Intrinsics.f(this.e, qgaVar.e) && Intrinsics.f(this.f, qgaVar.f) && Intrinsics.f(this.g, qgaVar.g) && Intrinsics.f(this.h, qgaVar.h) && Intrinsics.f(this.i, qgaVar.i) && Intrinsics.f(this.j, qgaVar.j);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.h;
        int iHashCode8 = (iHashCode7 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.i;
        int iHashCode9 = (iHashCode8 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        ZonedDateTime zonedDateTime3 = this.j;
        return iHashCode9 + (zonedDateTime3 != null ? zonedDateTime3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "WildfireAlertApiModel(id=", ", title=", this.b);
        rr4.B(sbS, ", shortName=", this.c, ", content=", this.d);
        rr4.B(sbS, ", contentHtml=", this.e, ", alertType=", this.f);
        sbS.append(", status=");
        sbS.append(this.g);
        sbS.append(", updatedAt=");
        sbS.append(this.h);
        sbS.append(", startDate=");
        sbS.append(this.i);
        sbS.append(", endDate=");
        sbS.append(this.j);
        sbS.append(")");
        return sbS.toString();
    }
}
