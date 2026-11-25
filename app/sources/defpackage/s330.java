package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s330 implements t330 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final ZonedDateTime e;

    public s330(String str, boolean z, String str2, String str3, ZonedDateTime zonedDateTime) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s330)) {
            return false;
        }
        s330 s330Var = (s330) obj;
        return this.a.equals(s330Var.a) && this.b == s330Var.b && Intrinsics.f(this.c, s330Var.c) && Intrinsics.f(this.d, s330Var.d) && Intrinsics.f(this.e, s330Var.e);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.e;
        return iHashCode2 + (zonedDateTime != null ? zonedDateTime.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "Ready(title=", this.a, ", isActive=", ", content=");
        rr4.B(sbR, this.c, ", status=", this.d, ", updatedAt=");
        sbR.append(this.e);
        sbR.append(")");
        return sbR.toString();
    }
}
