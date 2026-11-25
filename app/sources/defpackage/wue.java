package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wue implements zue {
    public final due a;
    public final jt7 b;

    public wue(due dueVar, jt7 jt7Var) {
        jt7Var.getClass();
        this.a = dueVar;
        this.b = jt7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wue)) {
            return false;
        }
        wue wueVar = (wue) obj;
        return this.a.equals(wueVar.a) && this.b == wueVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Error(error=" + this.a + ", routeStaticImageType=" + this.b + ")";
    }
}
