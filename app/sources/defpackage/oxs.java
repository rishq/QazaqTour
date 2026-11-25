package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oxs implements fmj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d74 b;

    public /* synthetic */ oxs(d74 d74Var, byte b) {
        this.a = b;
        this.b = d74Var;
    }

    @Override // defpackage.fmj
    public final void onResult(Object obj) {
        byte b = this.a;
        d74 d74Var = this.b;
        switch (b) {
            case 0:
                if (!d74Var.u()) {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(obj);
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                if (!d74Var.u()) {
                    ect ectVar2 = gct.c;
                    th.getClass();
                    d74Var.resumeWith(new fct(th));
                }
                break;
        }
    }
}
