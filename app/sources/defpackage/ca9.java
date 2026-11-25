package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ca9 implements ea9 {
    public final iy5 a;

    public ca9(iy5 iy5Var) {
        iy5Var.getClass();
        this.a = iy5Var;
    }

    @Override // defpackage.ea9
    public final iy5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ca9) && this.a == ((ca9) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Loading(connectableDevice=" + this.a + ")";
    }
}
