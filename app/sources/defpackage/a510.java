package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a510 extends b510 {
    public final r020.b a;
    public final long b;

    public a510(r020.b bVar, long j) {
        bVar.getClass();
        this.a = bVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a510)) {
            return false;
        }
        a510 a510Var = (a510) obj;
        return this.a == a510Var.a && this.b == a510Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ByRemoteId(type=" + this.a + ", id=" + this.b + ")";
    }
}
