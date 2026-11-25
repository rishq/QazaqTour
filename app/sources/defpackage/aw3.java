package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aw3 implements cj9 {
    public final wv3 b;
    public volatile boolean c;

    public aw3(wv3 wv3Var) {
        this.b = wv3Var;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c = true;
        this.b.cancel();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c;
    }
}
