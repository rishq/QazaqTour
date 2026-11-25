package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tl8 implements wv3 {
    public final Executor b;
    public final wv3 c;

    public tl8(Executor executor, wv3 wv3Var) {
        this.b = executor;
        this.c = wv3Var;
    }

    @Override // defpackage.wv3
    public final boolean M0() {
        return this.c.M0();
    }

    @Override // defpackage.wv3
    public final void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.wv3
    public final wv3 clone() {
        return new tl8(this.b, this.c.clone());
    }

    @Override // defpackage.wv3
    public final n6t e0() {
        return this.c.e0();
    }

    @Override // defpackage.wv3
    public final void n0(iw3 iw3Var) {
        this.c.n0(new lng(this, iw3Var, false, (byte) 24));
    }
}
