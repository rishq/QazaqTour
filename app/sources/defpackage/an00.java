package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class an00 {
    public static final xm00 Companion = new xm00();
    public static final xvh[] f = {null, null, null, myh.a(f2i.PUBLICATION, new wi00(4)), null};
    public final String a;
    public final String b;
    public final String c;
    public final zm00 d;
    public final Integer e;

    public /* synthetic */ an00(int i, String str, String str2, String str3, zm00 zm00Var, Integer num) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, wm00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = zm00Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an00)) {
            return false;
        }
        an00 an00Var = (an00) obj;
        return Intrinsics.f(this.a, an00Var.a) && Intrinsics.f(this.b, an00Var.b) && Intrinsics.f(this.c, an00Var.c) && this.d == an00Var.d && Intrinsics.f(this.e, an00Var.e);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        zm00 zm00Var = this.d;
        int iHashCode2 = (iHashCode + (zm00Var == null ? 0 : zm00Var.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TerrainCondition(title=", this.a, ", description=", this.b, ", conditionKey=");
        sbW.append(this.c);
        sbW.append(", subtitleSource=");
        sbW.append(this.d);
        sbW.append(", relatedReviewCount=");
        return jwo.l(sbW, this.e, ")");
    }
}
