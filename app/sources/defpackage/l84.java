package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l84 implements uw3 {
    public final /* synthetic */ o84 b;

    public /* synthetic */ l84(o84 o84Var) {
        this.b = o84Var;
    }

    public void a() {
        o84 o84Var = this.b;
        synchronized (o84Var.b) {
            try {
                if (((m84) o84Var.l) == m84.OPENED) {
                    o84Var.o((gqv) o84Var.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        String str;
        o84 o84Var = this.b;
        synchronized (o84Var.b) {
            oo3.D("Release completer expected to be null", ((tw3) o84Var.n) == null);
            o84Var.n = tw3Var;
            str = "Release[session=" + o84Var + "]";
        }
        return str;
    }
}
