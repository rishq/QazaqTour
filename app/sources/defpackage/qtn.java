package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qtn implements utn {
    public final long a;
    public final long b;
    public final crn c;
    public final yun d;
    public final String e;
    public final String f;
    public final vun g;

    public qtn(long j, long j2, String str, String str2, vun vunVar, int i) {
        crn crnVar;
        yun yunVar;
        if (j2 < 50) {
            crnVar = crn.WEAK;
        } else {
            crnVar = j2 < 80 ? crn.MEDIUM : crn.STRONG;
        }
        if (j2 < 50) {
            yunVar = yun.WEAK;
        } else {
            yunVar = j2 < 80 ? yun.MEDIUM : yun.STRONG;
        }
        vunVar = (i & 64) != 0 ? null : vunVar;
        crnVar.getClass();
        yunVar.getClass();
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = crnVar;
        this.d = yunVar;
        this.e = str;
        this.f = str2;
        this.g = vunVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qtn)) {
            return false;
        }
        qtn qtnVar = (qtn) obj;
        return this.a == qtnVar.a && this.b == qtnVar.b && this.c == qtnVar.c && this.d == qtnVar.d && Intrinsics.f(this.e, qtnVar.e) && Intrinsics.f(this.f, qtnVar.f) && Intrinsics.f(this.g, qtnVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a((this.d.hashCode() + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31, this.e);
        String str = this.f;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        vun vunVar = this.g;
        return iHashCode + (vunVar != null ? vunVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "Header(suggestionId=", ", probability=");
        sbP.append(this.b);
        sbP.append(", probabilityConfidence=");
        sbP.append(this.c);
        sbP.append(", probabilityTextConfidence=");
        sbP.append(this.d);
        sbP.append(", displayName=");
        sbP.append(this.e);
        sbP.append(", subTitle=");
        sbP.append(this.f);
        sbP.append(", image=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }
}
