package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ltk implements nzn {
    public final xqi b;
    public final nzn c;
    public int d = -1;

    public ltk(xqi xqiVar, nzn nznVar) {
        this.b = xqiVar;
        this.c = nznVar;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        int i = this.d;
        int i2 = this.b.g;
        if (i != i2) {
            this.d = i2;
            this.c.a(obj);
        }
    }

    public final void b() {
        this.b.j(this);
    }
}
