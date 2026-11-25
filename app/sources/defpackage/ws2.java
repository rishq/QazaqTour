package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ws2 {
    public final Object a;
    public final n5r b;
    public final bcr c;

    public ws2(Object obj, n5r n5rVar, mu2 mu2Var) {
        this.a = obj;
        if (n5rVar == null) {
            k530.j("Null priority");
            throw null;
        }
        this.b = n5rVar;
        this.c = mu2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ws2)) {
            return false;
        }
        ws2 ws2Var = (ws2) obj;
        if (!this.a.equals(ws2Var.a) || !this.b.equals(ws2Var.b)) {
            return false;
        }
        bcr bcrVar = ws2Var.c;
        bcr bcrVar2 = this.c;
        if (bcrVar2 == null) {
            return bcrVar == null;
        }
        return bcrVar2.equals(bcrVar);
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        bcr bcrVar = this.c;
        return ((bcrVar == null ? 0 : bcrVar.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + ", productData=" + this.c + ", eventContext=null}";
    }
}
