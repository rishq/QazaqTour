package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wlu implements ylu {
    public final qlu a;
    public final yhz b;

    public wlu(qlu qluVar, yhz yhzVar) {
        this.a = qluVar;
        this.b = yhzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wlu)) {
            return false;
        }
        wlu wluVar = (wlu) obj;
        return this.a.equals(wluVar.a) && this.b.equals(wluVar.b);
    }

    @Override // defpackage.ylu
    public final rlu getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Trail(id=" + this.a + ", viewState=" + this.b + ")";
    }
}
