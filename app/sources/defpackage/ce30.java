package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ce30 {
    public final ufx a;
    public final tc30 b;
    public final ufx c;
    public final tc30 d;
    public final yfx e;
    public final ufx f;
    public final ufx g;

    public ce30(yfx yfxVar, tc30 tc30Var, yfx yfxVar2, tc30 tc30Var2, yfx yfxVar3, yfx yfxVar4, yfx yfxVar5) {
        this.a = yfxVar;
        this.b = tc30Var;
        this.c = yfxVar2;
        this.d = tc30Var2;
        this.e = yfxVar3;
        this.f = yfxVar4;
        this.g = yfxVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce30)) {
            return false;
        }
        ce30 ce30Var = (ce30) obj;
        return Intrinsics.f(this.a, ce30Var.a) && Intrinsics.f(this.b, ce30Var.b) && Intrinsics.f(this.c, ce30Var.c) && Intrinsics.f(this.d, ce30Var.d) && this.e.equals(ce30Var.e) && Intrinsics.f(this.f, ce30Var.f) && Intrinsics.f(this.g, ce30Var.g);
    }

    public final int hashCode() {
        ufx ufxVar = this.a;
        int iHashCode = (ufxVar == null ? 0 : ufxVar.hashCode()) * 31;
        tc30 tc30Var = this.b;
        int iHashCode2 = (iHashCode + (tc30Var == null ? 0 : tc30Var.hashCode())) * 31;
        ufx ufxVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (ufxVar2 == null ? 0 : ufxVar2.hashCode())) * 31;
        tc30 tc30Var2 = this.d;
        int iB = u.b((iHashCode3 + (tc30Var2 == null ? 0 : tc30Var2.hashCode())) * 31, 31, this.e.b);
        ufx ufxVar3 = this.f;
        int iHashCode4 = (iB + (ufxVar3 == null ? 0 : ufxVar3.hashCode())) * 31;
        ufx ufxVar4 = this.g;
        return iHashCode4 + (ufxVar4 != null ? ufxVar4.hashCode() : 0);
    }

    public final String toString() {
        return "Theme(backgroundColor=" + this.a + ", backgroundImage=" + this.b + ", cardColor=" + this.c + ", cardImage=" + this.d + ", textColor=" + this.e + ", textColorSecondary=" + this.f + ", accentColor=" + this.g + ")";
    }
}
