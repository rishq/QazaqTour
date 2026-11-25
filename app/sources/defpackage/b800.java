package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b800 {
    public final tfg a;
    public final int b;

    public b800(int i, tfg tfgVar) {
        this.a = tfgVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b800)) {
            return false;
        }
        b800 b800Var = (b800) obj;
        return this.a.equals(b800Var.a) && this.b == b800Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "MappedTabs(tabs=" + this.a + ", initialTabIndex=" + this.b + ")";
    }
}
