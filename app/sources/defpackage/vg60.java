package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vg60 extends wx30 {
    public int c;
    public final int d;
    public final /* synthetic */ bh60 e;

    public vg60(bh60 bh60Var) {
        super((byte) 3);
        this.e = bh60Var;
        this.c = 0;
        this.d = bh60Var.n();
    }

    @Override // defpackage.wx30
    public final byte a() {
        int i = this.c;
        if (i < this.d) {
            this.c = i + 1;
            return this.e.k(i);
        }
        ea20.f();
        return (byte) 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.d;
    }
}
