package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ozr {
    public final kfx a;
    public final String b;
    public final String c;
    public final Long d;
    public final Instant e;
    public final String f;
    public final String g;

    public ozr(kfx kfxVar, String str, String str2, Long l, Instant instant, String str3, String str4) {
        kfxVar.getClass();
        str.getClass();
        str2.getClass();
        this.a = kfxVar;
        this.b = str;
        this.c = str2;
        this.d = l;
        this.e = instant;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozr)) {
            return false;
        }
        ozr ozrVar = (ozr) obj;
        return this.a == ozrVar.a && Intrinsics.f(this.b, ozrVar.b) && Intrinsics.f(this.c, ozrVar.c) && Intrinsics.f(this.d, ozrVar.d) && Intrinsics.f(this.e, ozrVar.e) && Intrinsics.f(this.f, ozrVar.f) && Intrinsics.f(this.g, ozrVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Long l = this.d;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Instant instant = this.e;
        int iHashCode2 = (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RawStyleFile(origin=");
        sb.append(this.a);
        sb.append(", fileName=");
        sb.append(this.b);
        sb.append(", path=");
        sb.append(this.c);
        sb.append(", sizeBytes=");
        sb.append(this.d);
        sb.append(", lastModified=");
        sb.append(this.e);
        sb.append(", json=");
        sb.append(this.f);
        sb.append(", readError=");
        return u.p(sb, this.g, ")");
    }
}
