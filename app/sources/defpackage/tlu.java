package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tlu implements ylu {
    public final mlu a;
    public final qz1 b;

    public tlu(mlu mluVar, qz1 qz1Var) {
        this.a = mluVar;
        this.b = qz1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tlu)) {
            return false;
        }
        tlu tluVar = (tlu) obj;
        return this.a.equals(tluVar.a) && this.b.equals(tluVar.b);
    }

    @Override // defpackage.ylu
    public final rlu getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Area(id=" + this.a + ", viewState=" + this.b + ")";
    }
}
