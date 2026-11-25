package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y7t {
    public final nv2 a;
    public final oay b;
    public final ww3 c;
    public final ww3 d;
    public final tw3 e;
    public final tw3 f;
    public boolean g = false;
    public boolean h = false;
    public ed4 i;

    public y7t(nv2 nv2Var, oay oayVar) {
        this.a = nv2Var;
        this.b = oayVar;
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        try {
            this.e = tw3Var;
            tw3Var.a = "CaptureCompleteFuture";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        this.c = ww3Var;
        tw3 tw3Var2 = new tw3();
        tw3Var2.c = new k8t();
        ww3 ww3Var2 = new ww3(tw3Var2);
        tw3Var2.b = ww3Var2;
        try {
            this.f = tw3Var2;
            tw3Var2.a = "RequestCompleteFuture";
        } catch (Exception e2) {
            ww3Var2.a(e2);
        }
        this.d = ww3Var2;
    }

    public final void a() {
        nv2 nv2Var = this.a;
        boolean z = nv2Var.j;
        if (!z || nv2Var.a()) {
            if (!z) {
                oo3.D("The callback can only complete once.", !this.d.c.isDone());
            }
            this.f.a(null);
        }
    }

    public final void b() {
        egj.R();
        if (this.g || this.h) {
            return;
        }
        this.h = true;
        bbg bbgVar = this.a.d;
        if (bbgVar != null) {
            bbgVar.b();
        }
    }
}
