package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mby implements pby {
    public final cpy a;
    public final cpy b;

    public mby(cpy cpyVar, cpy cpyVar2) {
        this.a = cpyVar;
        this.b = cpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mby)) {
            return false;
        }
        mby mbyVar = (mby) obj;
        return this.a.equals(mbyVar.a) && this.b.equals(mbyVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Loaded(distanceText=" + this.a + ", elevationGainText=" + this.b + ")";
    }
}
