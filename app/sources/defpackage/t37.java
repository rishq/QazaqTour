package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t37 implements y37 {
    public final boolean a;
    public final bge b;

    public t37(boolean z, bge bgeVar) {
        this.a = z;
        this.b = bgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t37)) {
            return false;
        }
        t37 t37Var = (t37) obj;
        return this.a == t37Var.a && this.b.equals(t37Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MockEntitlementToggle(enabled=" + this.a + ", feature=" + this.b + ")";
    }
}
