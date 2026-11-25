package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j27 implements m27 {
    public final oyk a;
    public final boolean b;

    public j27(oyk oykVar, boolean z) {
        this.a = oykVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j27)) {
            return false;
        }
        j27 j27Var = (j27) obj;
        return this.a == j27Var.a && this.b == j27Var.b;
    }

    public final int hashCode() {
        oyk oykVar = this.a;
        return Boolean.hashCode(this.b) + ((oykVar == null ? 0 : oykVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Carousel(lastRecapPage=" + this.a + ", fromFlyover=" + this.b + ")";
    }

    public /* synthetic */ j27() {
        this(null, false);
    }
}
