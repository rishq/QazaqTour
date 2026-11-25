package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class omv {
    public static final nmv Companion = new nmv();
    public final String a;
    public final String b;
    public final String c;
    public final float d;
    public final Float e;
    public final String f;
    public final float g;
    public final Float h;
    public final Long i;
    public final Long j;
    public final long k;
    public final Float l;
    public final Float m;

    public /* synthetic */ omv(int i, String str, String str2, String str3, float f, Float f2, String str4, float f3, Float f4, Long l, Long l2, long j, Float f5, Float f6) {
        if (1103 != (i & 1103)) {
            waj.j0(i, 1103, mmv.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = f2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        this.g = f3;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = f4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = l2;
        }
        this.k = j;
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = f5;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = f6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omv)) {
            return false;
        }
        omv omvVar = (omv) obj;
        return Intrinsics.f(this.a, omvVar.a) && Intrinsics.f(this.b, omvVar.b) && Intrinsics.f(this.c, omvVar.c) && Float.compare(this.d, omvVar.d) == 0 && Intrinsics.f(this.e, omvVar.e) && Intrinsics.f(this.f, omvVar.f) && Float.compare(this.g, omvVar.g) == 0 && Intrinsics.f(this.h, omvVar.h) && Intrinsics.f(this.i, omvVar.i) && Intrinsics.f(this.j, omvVar.j) && this.k == omvVar.k && Intrinsics.f(this.l, omvVar.l) && Intrinsics.f(this.m, omvVar.m);
    }

    public final int hashCode() {
        int iB = h18.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), this.d, 31);
        Float f = this.e;
        int iHashCode = (iB + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.f;
        int iB2 = h18.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.g, 31);
        Float f2 = this.h;
        int iHashCode2 = (iB2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l = this.i;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.j;
        int iB3 = u.b((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.k);
        Float f3 = this.l;
        int iHashCode4 = (iB3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.m;
        return iHashCode4 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SerializableLocationLog(latitude=", this.a, ", longitude=", this.b, ", altitude=");
        sbW.append(this.c);
        sbW.append(", horizontalAccuracy=");
        sbW.append(this.d);
        sbW.append(", verticalAccuracy=");
        sbW.append(this.e);
        sbW.append(", provider=");
        sbW.append(this.f);
        sbW.append(", speed=");
        sbW.append(this.g);
        sbW.append(", speedAccuracy=");
        sbW.append(this.h);
        sbW.append(", elapsedRealtimeNanos=");
        coi.t(sbW, this.i, ", elapsedRealtimeUncertaintyNanos=", this.j, ", time=");
        sbW.append(this.k);
        sbW.append(", bearing=");
        sbW.append(this.l);
        sbW.append(", bearingAccuracy=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }

    public omv(String str, String str2, String str3, float f, Float f2, String str4, float f3, Float f4, Long l, Long l2, long j, Float f5, Float f6) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
        this.e = f2;
        this.f = str4;
        this.g = f3;
        this.h = f4;
        this.i = l;
        this.j = l2;
        this.k = j;
        this.l = f5;
        this.m = f6;
    }
}
