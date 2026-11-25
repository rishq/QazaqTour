package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rz20 {
    public final ZonedDateTime a;
    public final ZonedDateTime b;
    public final qz20 c;
    public final String d;
    public final String e;

    public rz20(ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, qz20 qz20Var, String str, String str2) {
        zonedDateTime.getClass();
        zonedDateTime2.getClass();
        qz20Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = zonedDateTime;
        this.b = zonedDateTime2;
        this.c = qz20Var;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz20)) {
            return false;
        }
        rz20 rz20Var = (rz20) obj;
        return Intrinsics.f(this.a, rz20Var.a) && Intrinsics.f(this.b, rz20Var.b) && this.c == rz20Var.c && Intrinsics.f(this.d, rz20Var.d) && Intrinsics.f(this.e, rz20Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SunAndMoon(sunrise=");
        sb.append(this.a);
        sb.append(", sunset=");
        sb.append(this.b);
        sb.append(", moonPhase=");
        sb.append(this.c);
        sb.append(", totalDaylightDescription=");
        sb.append(this.d);
        sb.append(", moonPhaseDescription=");
        return u.p(sb, this.e, ")");
    }
}
