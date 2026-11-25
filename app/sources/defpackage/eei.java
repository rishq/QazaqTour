package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eei {
    public final iym a;
    public final boolean b;
    public final String c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public eei(iym iymVar, boolean z, String str, int i, boolean z2, boolean z3, boolean z4, boolean z5) {
        iymVar.getClass();
        str.getClass();
        this.a = iymVar;
        this.b = z;
        this.c = str;
        this.d = i;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eei)) {
            return false;
        }
        eei eeiVar = (eei) obj;
        return Intrinsics.f(this.a, eeiVar.a) && this.b == eeiVar.b && Intrinsics.f(this.c, eeiVar.c) && this.d == eeiVar.d && this.e == eeiVar.e && this.f == eeiVar.f && this.g == eeiVar.g && this.h == eeiVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b(jg3.b(jg3.b(d6e.a(this.d, fbu.a(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinkedTrailViewState(status=");
        sb.append(this.a);
        sb.append(", showEditButton=");
        sb.append(this.b);
        sb.append(", name=");
        fbu.s(this.d, this.c, ", buttonTextResId=", ", isButtonVisible=", sb);
        cy3.r(", isSectionVisible=", ", isInfoVisible=", sb, this.e, this.f);
        return rr4.m(", isLinkActivityButtonEnable=", ")", sb, this.g, this.h);
    }
}
