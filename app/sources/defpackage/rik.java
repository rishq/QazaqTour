package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rik {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final Instant f;

    public rik(String str, String str2, long j, long j2, long j3, Instant instant) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rik)) {
            return false;
        }
        rik rikVar = (rik) obj;
        return Intrinsics.f(this.a, rikVar.a) && Intrinsics.f(this.b, rikVar.b) && this.c == rikVar.c && this.d == rikVar.d && this.e == rikVar.e && Intrinsics.f(this.f, rikVar.f);
    }

    public final int hashCode() {
        int iB = u.b(u.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Instant instant = this.f;
        return iB + (instant == null ? 0 : instant.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("StylePack(styleUri=", this.a, ", glyphsRasterizationMode=", this.b, ", requiredResourceCount=");
        sbW.append(this.c);
        u.B(this.d, ", completedResourceCount=", ", completedResourceSize=", sbW);
        sbW.append(this.e);
        sbW.append(", expires=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
