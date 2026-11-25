package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayk extends aij {
    public final vyv b;

    public ayk(vyv vyvVar) {
        this.b = vyvVar;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        return new ahe(this.b.d, cykVar.p, cykVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ayk) && this.b.equals(((ayk) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "GenerateShareAssetInitiated(shareTarget=" + this.b + ")";
    }
}
