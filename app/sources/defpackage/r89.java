package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r89 {
    public final iym a;
    public final p89 b;
    public final h40 c;

    public r89(iym iymVar, p89 p89Var, h40 h40Var) {
        h40Var.getClass();
        this.a = iymVar;
        this.b = p89Var;
        this.c = h40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r89)) {
            return false;
        }
        r89 r89Var = (r89) obj;
        return this.a.equals(r89Var.a) && this.b.equals(r89Var.b) && Intrinsics.f(this.c, r89Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DetailsBottomCtasViewState(downloadButton=" + this.a + ", navigateButton=" + this.b + ", mapIdentity=" + this.c + ")";
    }
}
