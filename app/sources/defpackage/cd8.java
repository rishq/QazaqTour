package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cd8 implements lfy {
    public final String a;
    public final dd8 b;

    public cd8(String str, dd8 dd8Var) {
        dd8Var.getClass();
        this.a = str;
        this.b = dd8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd8)) {
            return false;
        }
        cd8 cd8Var = (cd8) obj;
        return this.a.equals(cd8Var.a) && this.b == cd8Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + fbu.a(-1678023848, 31, this.a);
    }

    public final String toString() {
        return "SetProperty(key=location.permission, value=" + this.a + ", scope=" + this.b + ")";
    }
}
