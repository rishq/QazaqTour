package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s8q {
    public final long a;
    public final String b;
    public final r8q c;
    public final String d;

    public s8q(long j, String str, r8q r8qVar, String str2) {
        this.a = j;
        this.b = str;
        this.c = r8qVar;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8q)) {
            return false;
        }
        s8q s8qVar = (s8q) obj;
        return uhj.w(this.a, s8qVar.a) && Intrinsics.f(this.b, s8qVar.b) && Intrinsics.f(this.c, s8qVar.c) && Intrinsics.f(this.d, s8qVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        r8q r8qVar = this.c;
        int iHashCode3 = (iHashCode2 + (r8qVar == null ? 0 : r8qVar.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PhotoInfo(photoId=", String.valueOf(this.a), ", date=", this.b, ", user=");
        sbW.append(this.c);
        sbW.append(", thumbHash=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
