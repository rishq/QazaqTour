package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ndw {
    public final pew a;
    public final f45 b;
    public final jmc c;

    public ndw(pew pewVar, f45 f45Var, jmc jmcVar) {
        pewVar.getClass();
        f45Var.getClass();
        jmcVar.getClass();
        this.a = pewVar;
        this.b = f45Var;
        this.c = jmcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndw)) {
            return false;
        }
        ndw ndwVar = (ndw) obj;
        return Intrinsics.f(this.a, ndwVar.a) && Intrinsics.f(this.b, ndwVar.b) && Intrinsics.f(this.c, ndwVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PostStateEmission(postViewState=" + this.a + ", commentsViewState=" + this.b + ", feedParsingResources=" + this.c + ")";
    }
}
