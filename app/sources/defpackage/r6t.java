package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r6t extends t6t {
    public final /* synthetic */ usk a;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d;

    public r6t(usk uskVar, byte[] bArr, int i, int i2) {
        this.a = uskVar;
        this.b = i;
        this.c = bArr;
        this.d = i2;
    }

    @Override // defpackage.t6t
    public final long contentLength() {
        return this.b;
    }

    @Override // defpackage.t6t
    public final usk contentType() {
        return this.a;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) {
        xm3Var.write(this.c, this.d, this.b);
    }
}
