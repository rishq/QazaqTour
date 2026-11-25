package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tqc {
    public final boolean a;
    public final fqb b;
    public final rie c;

    public tqc(boolean z, fqb fqbVar, rie rieVar) {
        this.a = z;
        this.b = fqbVar;
        this.c = rieVar;
    }

    public final boolean a() {
        return this.a;
    }

    public final fqb b() {
        return this.b;
    }

    public final rie c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tqc)) {
            return false;
        }
        tqc tqcVar = (tqc) obj;
        return this.a == tqcVar.a && Intrinsics.f(this.b, tqcVar.b) && Intrinsics.f(this.c, tqcVar.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        fqb fqbVar = this.b;
        int iHashCode2 = (iHashCode + (fqbVar == null ? 0 : fqbVar.hashCode())) * 31;
        rie rieVar = this.c;
        return iHashCode2 + (rieVar != null ? rieVar.hashCode() : 0);
    }

    public final String toString() {
        return "ExecutedSearch(shouldEmitNewBounds=" + this.a + ", result=" + this.b + ", searchedViewport=" + this.c + ")";
    }
}
