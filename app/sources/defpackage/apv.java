package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class apv {
    public final String a;
    public final Instant b;
    public final Instant c;

    public apv(String str, Instant instant) {
        str.getClass();
        instant.getClass();
        this.a = str;
        this.b = instant;
        instant = instant.isAfter(Instant.MIN.plusSeconds(30L)) ? instant : null;
        this.c = instant != null ? instant.minusSeconds(30L) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof apv)) {
            return false;
        }
        apv apvVar = (apv) obj;
        return Intrinsics.f(this.a, apvVar.a) && Intrinsics.f(this.b, apvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AccessToken(value=" + this.a + ", expiresAt=" + this.b + ")";
    }
}
