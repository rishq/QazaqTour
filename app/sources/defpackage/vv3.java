package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vv3 {
    public final String a;
    public final String b;
    public final ZonedDateTime c;

    public vv3(String str, String str2, ZonedDateTime zonedDateTime) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv3)) {
            return false;
        }
        vv3 vv3Var = (vv3) obj;
        return Intrinsics.f(this.a, vv3Var.a) && Intrinsics.f(this.b, vv3Var.b) && this.c.equals(vv3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CalendarEventData(title=", this.a, ", description=", this.b, ", date=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
