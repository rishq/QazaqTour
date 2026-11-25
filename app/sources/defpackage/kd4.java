package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kd4 {
    public final jd4 a;
    public final Instant b;
    public final int c;
    public final String d;
    public final String e;
    public final float f;
    public final int g;

    public kd4(jd4 jd4Var, Instant instant, int i, String str, String str2, float f, int i2) {
        jd4Var.getClass();
        str.getClass();
        this.a = jd4Var;
        this.b = instant;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = f;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kd4) {
            kd4 kd4Var = (kd4) obj;
            if (this.a == kd4Var.a && Intrinsics.f(this.b, kd4Var.b) && this.c == kd4Var.c && Intrinsics.f(this.d, kd4Var.d) && Intrinsics.f(this.e, kd4Var.e) && Float.compare(this.f, kd4Var.f) == 0 && this.g == kd4Var.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Instant instant = this.b;
        int iA = fbu.a(d6e.a(this.c, (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31, 31), 31, this.d);
        String str = this.e;
        return Integer.hashCode(this.g) + h18.b((iA + (str != null ? str.hashCode() : 0)) * 31, this.f, 31);
    }

    public final String toString() {
        String strI = u.i("ProgressFraction(value=", this.f, ")");
        StringBuilder sb = new StringBuilder("UserProgress(participantStatus=");
        sb.append(this.a);
        sb.append(", enrolledAt=");
        sb.append(this.b);
        sb.append(", current=");
        jwo.n(this.c, ", label=", this.d, ", trailingLabel=", sb);
        rr4.B(sb, this.e, ", progressFraction=", strI, ", target=");
        return d6e.q(sb, ")", this.g);
    }
}
