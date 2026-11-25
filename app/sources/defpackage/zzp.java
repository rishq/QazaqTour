package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class zzp {
    public static final yzp Companion = new yzp();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ zzp(int i, String str, String str2, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp zzpVar = (zzp) obj;
        return Intrinsics.f(this.a, zzpVar.a) && Intrinsics.f(this.b, zzpVar.b) && Intrinsics.f(this.c, zzpVar.c) && Intrinsics.f(this.d, zzpVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return rr4.r(rr4.w("PermitOverviewApiModel(description=", this.a, ", seasonInformation=", this.b, ", availabilityInformation="), this.c, ", quotaDetails=", this.d, ")");
    }

    public zzp(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = null;
    }
}
