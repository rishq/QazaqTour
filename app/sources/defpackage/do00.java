package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class do00 implements p33 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ do00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.p33
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eo00) obj).k = true;
                break;
            case 1:
                ((eo00) obj).k = true;
                break;
            case 2:
                ((eo00) obj).k = true;
                break;
            default:
                v33 v33Var = (v33) obj;
                boolean z = v33Var.r.m() == 1.0f;
                if (z != v33Var.x) {
                    v33Var.x = z;
                    v33Var.o.invalidateSelf();
                }
                break;
        }
    }
}
