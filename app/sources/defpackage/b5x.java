package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b5x {
    public final cpy a;
    public final cpy b;
    public final cpy c;

    public b5x(cpy cpyVar, cpy cpyVar2, apy apyVar) {
        cpyVar.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5x)) {
            return false;
        }
        b5x b5xVar = (b5x) obj;
        return Intrinsics.f(this.a, b5xVar.a) && Intrinsics.f(this.b, b5xVar.b) && Intrinsics.f(this.c, b5xVar.c);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        return iB + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "StatItemViewState(value=" + this.a + ", label=" + this.b + ", unit=" + this.c + ")";
    }
}
