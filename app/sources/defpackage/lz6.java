package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lz6 implements dp00 {
    public final int b;

    public lz6(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        k530.l("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.dp00
    public final mp00 a(bq00 bq00Var, wcg wcgVar) {
        if (wcgVar instanceof rox) {
            return ((rox) wcgVar).c == b98.MEMORY_CACHE ? new p5n(bq00Var, wcgVar) : new mz6(bq00Var, wcgVar, this.b);
        }
        return new p5n(bq00Var, wcgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lz6) {
            return this.b == ((lz6) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.b * 31);
    }
}
