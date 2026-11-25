package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uyb {
    public static final uyb h = new uyb(0L, (n6p) null, (apy) null, (cpy) null, false, (oh3) null, 126);
    public final long a;
    public final n6p b;
    public final cpy c;
    public final cpy d;
    public final boolean e;
    public final oh3 f;
    public final boolean g;

    public uyb(long j, n6p n6pVar, apy apyVar, cpy cpyVar, boolean z, oh3 oh3Var, int i) {
        this(j, (i & 2) != 0 ? null : n6pVar, (cpy) ((i & 4) != 0 ? new apy("") : apyVar), (i & 8) != 0 ? new apy("") : cpyVar, (i & 16) != 0 ? true : z, (i & 32) != 0 ? new lh3(false) : oh3Var, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uyb)) {
            return false;
        }
        uyb uybVar = (uyb) obj;
        return s30.a(this.a, uybVar.a) && Intrinsics.f(this.b, uybVar.b) && Intrinsics.f(this.c, uybVar.c) && Intrinsics.f(this.d, uybVar.d) && this.e == uybVar.e && Intrinsics.f(this.f, uybVar.f) && this.g == uybVar.g;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        n6p n6pVar = this.b;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + jg3.b(rr4.b(this.d, rr4.b(this.c, (iHashCode + (n6pVar == null ? 0 : n6pVar.hashCode())) * 31, 31), 31), 31, this.e)) * 31);
    }

    public final String toString() {
        String strB = s30.b(this.a);
        StringBuilder sb = new StringBuilder("ExploreTheParkViewState(parkId=");
        sb.append(strB);
        sb.append(", parkAssetIdentifier=");
        sb.append(this.b);
        sb.append(", title=");
        sh5.w(sb, this.c, ", description=", this.d, ", visited=");
        sb.append(this.e);
        sb.append(", buttonConfig=");
        sb.append(this.f);
        sb.append(", stampUpdateLoading=");
        return u.m(")", sb, this.g);
    }

    public uyb(long j, n6p n6pVar, cpy cpyVar, cpy cpyVar2, boolean z, oh3 oh3Var, boolean z2) {
        cpyVar.getClass();
        cpyVar2.getClass();
        oh3Var.getClass();
        this.a = j;
        this.b = n6pVar;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = z;
        this.f = oh3Var;
        this.g = z2;
    }
}
