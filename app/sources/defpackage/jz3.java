package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jz3 implements a24 {
    public final dmv a;
    public final nz3 b;
    public final int c;

    public jz3(nz3 nz3Var, dmv dmvVar, int i) {
        this.b = nz3Var;
        this.a = dmvVar;
        this.c = i;
    }

    @Override // defpackage.a24
    public final lpi a() {
        chj.D("Camera2CapturePipeline", "invokePreCapture");
        return k4q.c0(u5e.a(this.b.a(this.c)), new ox50(new gz3((byte) 1), (byte) 26), this.a);
    }

    @Override // defpackage.a24
    public final lpi b() {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            ((lz3) this.b.i).c();
            tw3Var.a(null);
            tw3Var.a = "invokePostCaptureFuture";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        return ww3Var;
    }
}
