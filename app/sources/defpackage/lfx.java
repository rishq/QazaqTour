package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfx {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final long g;
    public final Instant h;
    public final String i;
    public final kfx j;
    public final nfx k;

    public lfx(String str, String str2, String str3, String str4, long j, long j2, long j3, Instant instant, String str5, kfx kfxVar, nfx nfxVar) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = instant;
        this.i = str5;
        this.j = kfxVar;
        this.k = nfxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfx)) {
            return false;
        }
        lfx lfxVar = (lfx) obj;
        return Intrinsics.f(this.a, lfxVar.a) && this.b.equals(lfxVar.b) && Intrinsics.f(this.c, lfxVar.c) && Intrinsics.f(this.d, lfxVar.d) && this.e == lfxVar.e && this.f == lfxVar.f && this.g == lfxVar.g && Intrinsics.f(this.h, lfxVar.h) && Intrinsics.f(this.i, lfxVar.i) && this.j == lfxVar.j && Intrinsics.f(this.k, lfxVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iB = u.b(u.b(u.b(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        Instant instant = this.h;
        int iHashCode = (iB + (instant == null ? 0 : instant.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        kfx kfxVar = this.j;
        int iHashCode3 = (iHashCode2 + (kfxVar == null ? 0 : kfxVar.hashCode())) * 31;
        nfx nfxVar = this.k;
        return iHashCode3 + (nfxVar != null ? nfxVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("StylePackEntry(styleUri=", this.a, ", derivedFileName=", this.b, ", metadataLayerUid=");
        rr4.B(sbW, this.c, ", glyphsRasterizationMode=", this.d, ", requiredResourceCount=");
        sbW.append(this.e);
        u.B(this.f, ", completedResourceCount=", ", completedResourceSize=", sbW);
        sbW.append(this.g);
        sbW.append(", expires=");
        sbW.append(this.h);
        sbW.append(", matchedFileName=");
        sbW.append(this.i);
        sbW.append(", matchedOrigin=");
        sbW.append(this.j);
        sbW.append(", resolvedRef=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
