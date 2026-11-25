package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qx20 {
    public static final px20 Companion = new px20();
    public static final xvh[] g = {myh.a(f2i.PUBLICATION, new wx10(17)), null, null, null, null, null};
    public final sx20 a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;

    public /* synthetic */ qx20(int i, sx20 sx20Var, String str, String str2, String str3, boolean z, String str4) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, ox20.a.getDescriptor());
            throw null;
        }
        this.a = sx20Var;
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
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx20)) {
            return false;
        }
        qx20 qx20Var = (qx20) obj;
        return this.a == qx20Var.a && Intrinsics.f(this.b, qx20Var.b) && Intrinsics.f(this.c, qx20Var.c) && Intrinsics.f(this.d, qx20Var.d) && this.e == qx20Var.e && Intrinsics.f(this.f, qx20Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iB = jg3.b((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.e);
        String str4 = this.f;
        return iB + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WearSchemaTurnByTurnBanner(type=");
        sb.append(this.a);
        sb.append(", iconName=");
        sb.append(this.b);
        sb.append(", description=");
        rr4.B(sb, this.c, ", distanceRemaining=", this.d, ", isPoi=");
        sb.append(this.e);
        sb.append(", poiImageUrl=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public qx20(sx20 sx20Var, String str, String str2, String str3, boolean z, String str4) {
        sx20Var.getClass();
        this.a = sx20Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = str4;
    }

    public /* synthetic */ qx20(sx20 sx20Var, String str, int i) {
        this(sx20Var, (i & 2) != 0 ? null : "ProceedStart", (i & 4) != 0 ? null : str, null, false, null);
    }
}
