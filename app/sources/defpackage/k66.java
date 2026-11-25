package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k66 {
    public final e36 a;

    public k66(e36 e36Var) {
        this.a = e36Var;
    }

    public boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        k66 k66Var = (k66) obj;
        return this.a == k66Var.a && a() == k66Var.a();
    }

    public final int hashCode() {
        return Boolean.hashCode(a()) + (this.a.hashCode() * 31);
    }
}
