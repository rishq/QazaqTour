package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z6p implements g7p {
    public final long a;
    public final String b;
    public final Integer c;
    public final ntk d;
    public final yo0 e;

    public z6p(long j, String str, Integer num, ntk ntkVar, yo0 yo0Var) {
        yo0Var.getClass();
        this.a = j;
        this.b = str;
        this.c = num;
        this.d = ntkVar;
        this.e = yo0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6p)) {
            return false;
        }
        z6p z6pVar = (z6p) obj;
        return this.a == z6pVar.a && this.b.equals(z6pVar.b) && Intrinsics.f(this.c, z6pVar.c) && Intrinsics.f(this.d, z6pVar.d) && this.e == z6pVar.e;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        ntk ntkVar = this.d;
        return this.e.hashCode() + ((iHashCode + (ntkVar != null ? Double.hashCode(ntkVar.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "DownloadEducation(parkId=", ", parkName=", this.b);
        sbS.append(", parkTrailCount=");
        sbS.append(this.c);
        sbS.append(", parkDownloadSizeMb=");
        sbS.append(this.d);
        sbS.append(", downloadLocation=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
