package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sby {
    public final gby a;
    public final cpy b;
    public final x8g c;
    public final m1r d;

    public sby(gby gbyVar, cpy cpyVar, x8g x8gVar, m1r m1rVar) {
        gbyVar.getClass();
        cpyVar.getClass();
        this.a = gbyVar;
        this.b = cpyVar;
        this.c = x8gVar;
        this.d = m1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sby)) {
            return false;
        }
        sby sbyVar = (sby) obj;
        return Intrinsics.f(this.a, sbyVar.a) && Intrinsics.f(this.b, sbyVar.b) && Intrinsics.f(this.c, sbyVar.c) && Intrinsics.f(this.d, sbyVar.d);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        x8g x8gVar = this.c;
        int iHashCode = (iB + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        m1r m1rVar = this.d;
        return iHashCode + (m1rVar != null ? m1rVar.hashCode() : 0);
    }

    public final String toString() {
        return "Row(action=" + this.a + ", text=" + this.b + ", leadingIcon=" + this.c + ", badge=" + this.d + ")";
    }
}
