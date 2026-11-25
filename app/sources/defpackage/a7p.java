package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a7p implements g7p {
    public final long a;
    public final ece b;
    public final String c;
    public final String d;

    public a7p(long j, ece eceVar, String str, String str2) {
        eceVar.getClass();
        this.a = j;
        this.b = eceVar;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7p)) {
            return false;
        }
        a7p a7pVar = (a7p) obj;
        return this.a == a7pVar.a && this.b == a7pVar.b && Intrinsics.f(this.c, a7pVar.c) && Intrinsics.f(this.d, a7pVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Gallery(parkId=");
        sb.append(this.a);
        sb.append(", initialTab=");
        sb.append(this.b);
        rr4.B(sb, ", topStartingPhotoCursor=", this.c, ", startingPhotoUrl=", this.d);
        sb.append(")");
        return sb.toString();
    }
}
