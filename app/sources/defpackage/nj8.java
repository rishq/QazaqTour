package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nj8 {
    public final tfj a;
    public final sol b;
    public final s9 c;
    public final fi8 d;

    public nj8(tfj tfjVar, sol solVar, s9 s9Var, fi8 fi8Var) {
        tfjVar.getClass();
        solVar.getClass();
        s9Var.getClass();
        fi8Var.getClass();
        this.a = tfjVar;
        this.b = solVar;
        this.c = s9Var;
        this.d = fi8Var;
    }

    public final void a(vj8 vj8Var) {
        vj8Var.getClass();
        rol rolVar = vj8Var.b;
        tfj.i(this.a, "DeepLinkRouter", "Routing to " + rolVar, null, 12);
        s9 s9Var = this.c;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        if (ws10Var.t()) {
            fi8 fi8Var = this.d;
            fi8Var.getClass();
            hk8 hk8Var = vj8Var.a;
            fi8Var.a.b(new qj8(true, gi8.b(hk8Var.a()), gi8.a(hk8Var), hk8Var.getPath(), hk8Var.getScheme()));
        }
        if (rolVar.b.isEmpty()) {
            return;
        }
        this.b.a(rolVar);
    }
}
