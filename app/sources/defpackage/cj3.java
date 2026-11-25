package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cj3 implements dj3 {
    public final gj3 a;

    public cj3(gj3 gj3Var) {
        this.a = gj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cj3) && this.a.equals(((cj3) obj).a);
    }

    @Override // defpackage.dj3
    public final gj3 getData() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "Park(data=" + this.a + ")";
    }
}
