package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vi60 extends wx30 {
    public final bwt c;
    public wx30 d;

    public vi60(wi60 wi60Var) {
        super((byte) 3);
        this.c = new bwt(wi60Var);
        this.d = b();
    }

    @Override // defpackage.wx30
    public final byte a() {
        wx30 wx30Var = this.d;
        if (wx30Var == null) {
            ea20.f();
            return (byte) 0;
        }
        byte bA = wx30Var.a();
        if (!this.d.hasNext()) {
            this.d = b();
        }
        return bA;
    }

    public final vg60 b() {
        bwt bwtVar = this.c;
        if (bwtVar.hasNext()) {
            return new vg60(bwtVar.b());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d != null;
    }
}
