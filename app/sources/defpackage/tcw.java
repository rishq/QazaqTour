package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tcw extends mxy {
    public final short c;
    public final short d;

    public tcw(mxy mxyVar, int i, int i2) {
        super(mxyVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // defpackage.mxy
    public final void a(ac3 ac3Var, byte[] bArr) {
        ac3Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
