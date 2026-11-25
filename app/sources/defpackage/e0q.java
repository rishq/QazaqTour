package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class e0q {
    public static final d0q Companion = new d0q();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ e0q(int i, Long l, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0q)) {
            return false;
        }
        e0q e0qVar = (e0q) obj;
        return Intrinsics.f(this.a, e0qVar.a) && Intrinsics.f(this.b, e0qVar.b) && Intrinsics.f(this.c, e0qVar.c) && Intrinsics.f(this.d, e0qVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return rr4.r(hza.g("PermitPeriodApiModel(id=", this.a, ", name=", this.b, ", availabilityType="), this.c, ", applicationUrl=", this.d, ")");
    }

    public e0q(Long l, String str, String str2) {
        this.a = l;
        this.b = str;
        this.c = "quota_only";
        this.d = str2;
    }
}
