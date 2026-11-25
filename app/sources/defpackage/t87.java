package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t87 implements v87 {
    public final apy a;
    public final String b;
    public final cpy c;
    public final boolean d;

    public t87(apy apyVar, String str, uoy uoyVar, boolean z) {
        this.a = apyVar;
        this.b = str;
        this.c = uoyVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t87)) {
            return false;
        }
        t87 t87Var = (t87) obj;
        return this.a.equals(t87Var.a) && Intrinsics.f(this.b, t87Var.b) && Intrinsics.f(this.c, t87Var.c) && this.d == t87Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        cpy cpyVar = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (cpyVar != null ? cpyVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "UserAndPrivacy(userName=" + this.a + ", userProfilePhotoUrl=" + this.b + ", updatedDateTime=" + this.c + ", isOwnedByUser=" + this.d + ")";
    }
}
