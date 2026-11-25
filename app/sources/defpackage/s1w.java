package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s1w implements u1w {
    public final di a;
    public final cpy b;
    public final cpy c;
    public final tfg d;
    public final boolean e;
    public final boolean f;

    public s1w(di diVar, apy apyVar, apy apyVar2, tfg tfgVar, boolean z, boolean z2) {
        this.a = diVar;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = tfgVar;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1w)) {
            return false;
        }
        s1w s1wVar = (s1w) obj;
        return this.a.equals(s1wVar.a) && Intrinsics.f(this.b, s1wVar.b) && Intrinsics.f(this.c, s1wVar.c) && this.d.equals(s1wVar.d) && this.e == s1wVar.e && this.f == s1wVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        cpy cpyVar = this.b;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.c;
        return Boolean.hashCode(this.f) + jg3.b(fbu.b((iHashCode2 + (cpyVar2 != null ? cpyVar2.hashCode() : 0)) * 31, 31, this.d.b), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flyover(flyover=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", date=");
        sb.append(this.c);
        sb.append(", stats=");
        sb.append(this.d);
        sb.append(", showShareButton=");
        return rr4.m(", isReplay=", ")", sb, this.e, this.f);
    }
}
