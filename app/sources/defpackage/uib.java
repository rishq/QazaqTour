package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class uib extends vib {
    public static final tib Companion = new tib();
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ uib(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, sib.a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uib)) {
            return false;
        }
        uib uibVar = (uib) obj;
        return Intrinsics.f(this.b, uibVar.b) && Intrinsics.f(this.c, uibVar.c) && Intrinsics.f(this.d, uibVar.d) && Intrinsics.f(this.e, uibVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return rr4.r(rr4.w("Search(query=", this.b, ", activityUid=", this.c, ", featureUid="), this.d, ", suitabilityUid=", this.e, ")");
    }

    public uib(String str, String str2, String str3, String str4) {
        str.getClass();
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }
}
