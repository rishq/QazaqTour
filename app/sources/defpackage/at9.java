package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class at9 implements bt9 {
    public final rs9 a;

    public at9(rs9 rs9Var) {
        rs9Var.getClass();
        this.a = rs9Var;
    }

    @Override // defpackage.bt9
    public final rs9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof at9) && this.a == ((at9) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Open(edge=" + this.a + ")";
    }
}
