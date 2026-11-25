package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vlu implements ylu {
    public final olu a;
    public final v6p b;

    public vlu(olu oluVar, v6p v6pVar) {
        this.a = oluVar;
        this.b = v6pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vlu)) {
            return false;
        }
        vlu vluVar = (vlu) obj;
        return this.a.equals(vluVar.a) && this.b.equals(vluVar.b);
    }

    @Override // defpackage.ylu
    public final rlu getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Park(id=" + this.a + ", viewState=" + this.b + ")";
    }
}
