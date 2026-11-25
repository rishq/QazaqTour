package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oiz extends piz {
    public final y60 a;
    public final tc5 b;

    public oiz(y60 y60Var, tc5 tc5Var) {
        y60Var.getClass();
        this.a = y60Var;
        this.b = tc5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oiz)) {
            return false;
        }
        oiz oizVar = (oiz) obj;
        return Intrinsics.f(this.a, oizVar.a) && Intrinsics.f(this.b, oizVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        tc5 tc5Var = this.b;
        return iHashCode + (tc5Var == null ? 0 : tc5Var.hashCode());
    }

    public final String toString() {
        return "TrailDownloadUiModel(id=" + this.a + ", mapIdentifier=" + this.b + ")";
    }
}
