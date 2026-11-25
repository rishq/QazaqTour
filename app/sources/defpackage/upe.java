package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class upe implements h6x {
    public final hey a;

    public upe(hey heyVar) {
        this.a = heyVar;
    }

    @Override // defpackage.h6x
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.h6x
    public final boolean b(ju2 ju2Var) {
        k2q k2qVar = ju2Var.b;
        if (k2qVar != k2q.UNREGISTERED && k2qVar != k2q.REGISTERED && k2qVar != k2q.REGISTER_ERROR) {
            return false;
        }
        this.a.d(ju2Var.a);
        return true;
    }
}
