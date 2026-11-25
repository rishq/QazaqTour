package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ulu implements ylu {
    public final nlu a;
    public final dsj b;
    public final slu c;

    public ulu(nlu nluVar, dsj dsjVar, slu sluVar) {
        this.a = nluVar;
        this.b = dsjVar;
        this.c = sluVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ulu)) {
            return false;
        }
        ulu uluVar = (ulu) obj;
        return this.a.equals(uluVar.a) && this.b.equals(uluVar.b) && this.c.equals(uluVar.c);
    }

    @Override // defpackage.ylu
    public final rlu getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (b40.c.m33hashCodeimpl(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "CustomRoute(id=" + this.a + ", viewState=" + this.b + ", image=" + this.c + ")";
    }
}
