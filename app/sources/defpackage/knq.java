package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class knq implements lnq {
    public final apy a;
    public final apy b;
    public final cpy c;
    public final boolean d;

    public knq(apy apyVar, apy apyVar2, apy apyVar3, boolean z) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knq)) {
            return false;
        }
        knq knqVar = (knq) obj;
        return this.a.equals(knqVar.a) && this.b.equals(knqVar.b) && Intrinsics.f(this.c, knqVar.c) && this.d == knqVar.d;
    }

    public final int hashCode() {
        int iB = cy3.b(this.a.a.hashCode() * 31, 31, this.b.a);
        cpy cpyVar = this.c;
        return Boolean.hashCode(this.d) + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        return "FullScreen(name=" + this.a + ", type=" + this.b + ", location=" + this.c + ", includeShareButton=" + this.d + ")";
    }
}
