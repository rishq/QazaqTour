package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tby {
    public final cpy a;
    public final cpy b;
    public final cpy c;
    public final pby d;
    public final tfg e;

    public tby(cpy cpyVar, cpy cpyVar2, cpy cpyVar3, pby pbyVar, tfg tfgVar) {
        cpyVar.getClass();
        cpyVar2.getClass();
        pbyVar.getClass();
        tfgVar.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = cpyVar3;
        this.d = pbyVar;
        this.e = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tby)) {
            return false;
        }
        tby tbyVar = (tby) obj;
        return Intrinsics.f(this.a, tbyVar.a) && Intrinsics.f(this.b, tbyVar.b) && Intrinsics.f(this.c, tbyVar.c) && Intrinsics.f(this.d, tbyVar.d) && Intrinsics.f(this.e, tbyVar.e);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        return this.e.b.hashCode() + ((this.d.hashCode() + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TapAnywhereMenuViewState(title=" + this.a + ", coordinatesText=" + this.b + ", subtitle=" + this.c + ", stats=" + this.d + ", rows=" + this.e + ")";
    }
}
