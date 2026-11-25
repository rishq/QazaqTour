package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pzr {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final Instant f;
    public final String g;

    public pzr(String str, String str2, long j, long j2, long j3, Instant instant, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = instant;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pzr)) {
            return false;
        }
        pzr pzrVar = (pzr) obj;
        return Intrinsics.f(this.a, pzrVar.a) && Intrinsics.f(this.b, pzrVar.b) && this.c == pzrVar.c && this.d == pzrVar.d && this.e == pzrVar.e && Intrinsics.f(this.f, pzrVar.f) && Intrinsics.f(this.g, pzrVar.g);
    }

    public final int hashCode() {
        int iB = u.b(u.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Instant instant = this.f;
        int iHashCode = (iB + (instant == null ? 0 : instant.hashCode())) * 31;
        String str = this.g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RawStylePack(styleUri=", this.a, ", glyphsRasterizationMode=", this.b, ", requiredResourceCount=");
        sbW.append(this.c);
        u.B(this.d, ", completedResourceCount=", ", completedResourceSize=", sbW);
        sbW.append(this.e);
        sbW.append(", expires=");
        sbW.append(this.f);
        return u.q(sbW, ", metadataLayerUid=", this.g, ")");
    }
}
