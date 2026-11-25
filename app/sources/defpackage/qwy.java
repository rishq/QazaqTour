package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qwy {
    public final bpy a;
    public final cwy b;

    public qwy(bpy bpyVar, cwy cwyVar) {
        this.a = bpyVar;
        this.b = cwyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qwy)) {
            return false;
        }
        qwy qwyVar = (qwy) obj;
        return this.a.equals(qwyVar.a) && this.b == qwyVar.b;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a.a) * 31;
        cwy cwyVar = this.b;
        return iHashCode + (cwyVar == null ? 0 : cwyVar.hashCode());
    }

    public final String toString() {
        return "ToastMessageState(message=" + this.a + ", action=" + this.b + ")";
    }
}
