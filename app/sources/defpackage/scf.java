package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class scf {
    public final ncf a;
    public final nf5 b;
    public final Function1 c;
    public final Function1 d;
    public final boolean e;
    public final int f;
    public final c6x g;

    public scf(ncf ncfVar, nf5 nf5Var, Function1 function1, Function1 function2, boolean z, int i, c6x c6xVar) {
        this.a = ncfVar;
        this.b = nf5Var;
        this.c = function1;
        this.d = function2;
        this.e = z;
        this.f = i;
        this.g = c6xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof scf)) {
            return false;
        }
        scf scfVar = (scf) obj;
        return this.a.equals(scfVar.a) && this.b.equals(scfVar.b) && this.c.equals(scfVar.c) && this.d.equals(scfVar.d) && this.e == scfVar.e && this.f == scfVar.f && this.g.equals(scfVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + d6e.a(this.f, jg3.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e), 31);
    }

    public final String toString() {
        return "GuideTrailSectionViewState(guideTrail=" + this.a + ", completedStatus=" + this.b + ", coverImageUrlFetcher=" + this.c + ", staticMapUrlFetcher=" + this.d + ", isSavedToAnyList=" + this.e + ", positionOneIndexed=" + this.f + ", downloadIndicatorViewState=" + this.g + ")";
    }
}
