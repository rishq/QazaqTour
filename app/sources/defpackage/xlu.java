package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xlu implements ylu {
    public final nlu a;
    public final eg b;
    public final slu c;

    public xlu(nlu nluVar, eg egVar, slu sluVar) {
        this.a = nluVar;
        this.b = egVar;
        this.c = sluVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xlu)) {
            return false;
        }
        xlu xluVar = (xlu) obj;
        return this.a.equals(xluVar.a) && this.b.equals(xluVar.b) && this.c.equals(xluVar.c);
    }

    @Override // defpackage.ylu
    public final rlu getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (b40.c.m33hashCodeimpl(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "UserMap(id=" + this.a + ", viewState=" + this.b + ", image=" + this.c + ")";
    }
}
