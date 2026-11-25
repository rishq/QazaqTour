package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ome implements h6x {
    public final hb20 a;
    public final hey b;

    public ome(hb20 hb20Var, hey heyVar) {
        this.a = hb20Var;
        this.b = heyVar;
    }

    @Override // defpackage.h6x
    public final boolean a(Exception exc) {
        this.b.c(exc);
        return true;
    }

    @Override // defpackage.h6x
    public final boolean b(ju2 ju2Var) {
        if (ju2Var.b == k2q.REGISTERED && !this.a.a(ju2Var)) {
            String str = ju2Var.c;
            if (str != null) {
                this.b.b(new rt2(str, ju2Var.e, ju2Var.f));
                return true;
            }
            k530.j("Null token");
        }
        return false;
    }
}
