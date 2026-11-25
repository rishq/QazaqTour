package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mpq {
    public final nqq a;
    public final String b;
    public final String c;

    public mpq(nqq nqqVar, String str, String str2) {
        this.a = nqqVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mpq)) {
            return false;
        }
        mpq mpqVar = (mpq) obj;
        return Intrinsics.f(this.a, mpqVar.a) && Intrinsics.f(this.b, mpqVar.b) && Intrinsics.f(this.c, mpqVar.c);
    }

    public final int hashCode() {
        nqq nqqVar = this.a;
        int iHashCode = (nqqVar == null ? 0 : nqqVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoiProfilePhoto(user=");
        sb.append(this.a);
        sb.append(", createdAt=");
        sb.append(this.b);
        sb.append(", attribution=");
        return u.p(sb, this.c, ")");
    }
}
