package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eqw extends n6x {
    public float c;

    public eqw(long j, float f) {
        super(j);
        this.c = f;
    }

    @Override // defpackage.n6x
    public final void a(n6x n6xVar) {
        n6xVar.getClass();
        this.c = ((eqw) n6xVar).c;
    }

    @Override // defpackage.n6x
    public final n6x b(long j) {
        return new eqw(j, this.c);
    }
}
