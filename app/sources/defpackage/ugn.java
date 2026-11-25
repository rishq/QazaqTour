package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ugn extends z4 {
    public final byte c;
    public final byte d;
    public final Callable e;

    /* JADX WARN: Multi-variable type inference failed */
    public ugn(qgn qgnVar, int i, int i2, Callable callable) {
        super(qgnVar);
        this.c = i;
        this.d = i2;
        this.e = callable;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        njn njnVar = this.b;
        Callable callable = this.e;
        byte b = this.d;
        byte b2 = this.c;
        if (b != b2) {
            njnVar.b(new tgn(mznVar, b2, b, callable));
            return;
        }
        sgn sgnVar = new sgn(mznVar, b2, callable);
        if (sgnVar.b()) {
            njnVar.b(sgnVar);
        }
    }
}
