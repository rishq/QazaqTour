package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x640 implements b640 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x640(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.b640
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sb60 sb60Var = (sb60) obj;
                if (!z) {
                    sb60.H(sb60Var);
                } else {
                    sb60Var.K();
                }
                break;
            default:
                if (((Boolean) qb40.d.c.a(xa40.u)).booleanValue()) {
                    ((rt50) obj).e(z);
                }
                break;
        }
    }
}
