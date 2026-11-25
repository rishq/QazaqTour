package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jl {
    public final boolean a;
    public final ncr b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final i1r g;

    static {
        new jl(false, ncr.c, false, false, false, false, null);
    }

    public jl(boolean z, ncr ncrVar, boolean z2, boolean z3, boolean z4, boolean z5, i1r i1rVar) {
        ncrVar.getClass();
        this.a = z;
        this.b = ncrVar;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl)) {
            return false;
        }
        jl jlVar = (jl) obj;
        return this.a == jlVar.a && Intrinsics.f(this.b, jlVar.b) && this.c == jlVar.c && this.d == jlVar.d && this.e == jlVar.e && this.f == jlVar.f && this.g == jlVar.g;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(jg3.b(jg3.b((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        i1r i1rVar = this.g;
        return iB + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityTabsHeaderAndOverlaysState(hasUnreadNotifications=");
        sb.append(this.a);
        sb.append(", profileAvatarViewState=");
        sb.append(this.b);
        sb.append(", showMapButton=");
        cy3.r(", isMapButtonExpanded=", ", showOfflineToast=", sb, this.c, this.d);
        cy3.r(", isForcedOffline=", ", userTierBadge=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
