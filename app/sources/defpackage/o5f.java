package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o5f {
    public final tfg a;
    public final int b;

    public o5f(int i, tfg tfgVar) {
        this.a = tfgVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5f)) {
            return false;
        }
        o5f o5fVar = (o5f) obj;
        return this.a.equals(o5fVar.a) && this.b == o5fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "GridMenuContent(tabs=" + this.a + ", initialTabIndex=" + this.b + ")";
    }
}
