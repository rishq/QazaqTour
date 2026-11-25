package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l5f implements m5f {
    public final tfg a;
    public final int b;

    public l5f(int i, tfg tfgVar) {
        this.a = tfgVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5f)) {
            return false;
        }
        l5f l5fVar = (l5f) obj;
        return this.a.equals(l5fVar.a) && this.b == l5fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Toggles(items=" + this.a + ", maxSelected=" + this.b + ")";
    }
}
