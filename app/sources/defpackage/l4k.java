package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l4k {
    public final i43 a;
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public l4k(i43 i43Var, int i) {
        if ((i & 1) != 0) {
            i43.Companion.getClass();
            i43Var = i43.c;
        }
        this(i43Var, false);
    }

    public static l4k a(l4k l4kVar, i43 i43Var, boolean z, int i) {
        if ((i & 1) != 0) {
            i43Var = l4kVar.a;
        }
        if ((i & 2) != 0) {
            z = l4kVar.b;
        }
        i43Var.getClass();
        return new l4k(i43Var, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4k)) {
            return false;
        }
        l4k l4kVar = (l4k) obj;
        return this.a == l4kVar.a && this.b == l4kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapLayerState(baseLayerStyle=" + this.a + ", clearSelectedFeaturePinTrigger=" + this.b + ")";
    }

    public l4k(i43 i43Var, boolean z) {
        i43Var.getClass();
        this.a = i43Var;
        this.b = z;
    }
}
