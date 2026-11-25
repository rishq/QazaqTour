package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hh9 extends i410 {
    public final i410 b;
    public final i410 c;

    public hh9(i410 i410Var, i410 i410Var2) {
        this.b = i410Var;
        this.c = i410Var2;
    }

    public static final i410 g(i410 i410Var, i410 i410Var2) {
        i410Var.getClass();
        i410Var2.getClass();
        if (i410Var.e()) {
            return i410Var2;
        }
        return i410Var2.e() ? i410Var : new hh9(i410Var, i410Var2);
    }

    @Override // defpackage.i410
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // defpackage.i410
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // defpackage.i410
    public final zg1 c(zg1 zg1Var) {
        zg1Var.getClass();
        return this.c.c(this.b.c(zg1Var));
    }

    @Override // defpackage.i410
    public final c410 d(vmh vmhVar) {
        vmhVar.getClass();
        c410 c410VarD = this.b.d(vmhVar);
        return c410VarD == null ? this.c.d(vmhVar) : c410VarD;
    }

    @Override // defpackage.i410
    public final vmh f(vmh vmhVar, sc20 sc20Var) {
        vmhVar.getClass();
        sc20Var.getClass();
        return this.c.f(this.b.f(vmhVar, sc20Var), sc20Var);
    }
}
