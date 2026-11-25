package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj20 implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yj20(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                b2 b2Var = (b2) obj;
                if (j7iVar == j7i.ON_DESTROY) {
                    b2Var.e();
                }
                break;
            default:
                al20 al20Var = (al20) obj;
                p8i p8iVar = al20Var.c;
                boolean zIsAtLeast = p8iVar.d.isAtLeast(k7i.CREATED);
                if (al20Var.d || (zIsAtLeast && j7iVar == j7i.ON_DESTROY)) {
                    p8iVar.f(j7iVar);
                }
                break;
        }
    }
}
