package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ff4 {
    public static final ef4 Companion = new ef4();
    public final String a;
    public final String b;
    public final ze4 c;

    public /* synthetic */ ff4(int i, String str, String str2, ze4 ze4Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ze4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff4)) {
            return false;
        }
        ff4 ff4Var = (ff4) obj;
        return Intrinsics.f(this.a, ff4Var.a) && Intrinsics.f(this.b, ff4Var.b) && Intrinsics.f(this.c, ff4Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ze4 ze4Var = this.c;
        return iHashCode2 + (ze4Var != null ? ze4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ChallengePageMetaDto(title=", this.a, ", challengeInfo=", this.b, ", challenge=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
