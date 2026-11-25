package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ye4 {
    public static final ve4 Companion = new ve4();
    public static final xvh[] h = {myh.a(f2i.PUBLICATION, new te4(0)), null, null, null, null, null, null};
    public final xe4 a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final float f;
    public final int g;

    public /* synthetic */ ye4(int i, xe4 xe4Var, String str, int i2, String str2, String str3, float f, int i3) {
        if (109 != (i & 109)) {
            waj.j0(i, 109, ue4.a.getDescriptor());
            throw null;
        }
        this.a = xe4Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.c = i2;
        this.d = str2;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        this.f = f;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye4)) {
            return false;
        }
        ye4 ye4Var = (ye4) obj;
        return this.a == ye4Var.a && Intrinsics.f(this.b, ye4Var.b) && this.c == ye4Var.c && Intrinsics.f(this.d, ye4Var.d) && Intrinsics.f(this.e, ye4Var.e) && Float.compare(this.f, ye4Var.f) == 0 && this.g == ye4Var.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = fbu.a(d6e.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d);
        String str2 = this.e;
        return Integer.hashCode(this.g) + h18.b((iA + (str2 != null ? str2.hashCode() : 0)) * 31, this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserProgress(participantStatus=");
        sb.append(this.a);
        sb.append(", enrolledAt=");
        sb.append(this.b);
        sb.append(", current=");
        jwo.n(this.c, ", label=", this.d, ", trailingLabel=", sb);
        sb.append(this.e);
        sb.append(", progressFraction=");
        sb.append(this.f);
        sb.append(", target=");
        return d6e.q(sb, ")", this.g);
    }
}
