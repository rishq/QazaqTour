package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a94 extends i410 {
    public final /* synthetic */ byte b;
    public final i410 c;

    public a94(i410 i410Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = i410Var;
                break;
            default:
                i410Var.getClass();
                this.c = i410Var;
                break;
        }
    }

    @Override // defpackage.i410
    public boolean a() {
        switch (this.b) {
            case 0:
                return this.c.a();
            default:
                return super.a();
        }
    }

    @Override // defpackage.i410
    public boolean b() {
        switch (this.b) {
            case 0:
                return true;
            default:
                return super.b();
        }
    }

    @Override // defpackage.i410
    public final zg1 c(zg1 zg1Var) {
        byte b = this.b;
        i410 i410Var = this.c;
        zg1Var.getClass();
        switch (b) {
            case 0:
                break;
        }
        return i410Var.c(zg1Var);
    }

    @Override // defpackage.i410
    public final c410 d(vmh vmhVar) {
        byte b = this.b;
        i410 i410Var = this.c;
        vmhVar.getClass();
        switch (b) {
            case 0:
                c410 c410VarD = i410Var.d(vmhVar);
                if (c410VarD == null) {
                    return null;
                }
                do4 do4VarC = vmhVar.c0().C();
                return ln1.L(c410VarD, do4VarC instanceof t310 ? (t310) do4VarC : null);
            default:
                return i410Var.d(vmhVar);
        }
    }

    @Override // defpackage.i410
    public final boolean e() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.e();
    }

    @Override // defpackage.i410
    public final vmh f(vmh vmhVar, sc20 sc20Var) {
        byte b = this.b;
        i410 i410Var = this.c;
        vmhVar.getClass();
        sc20Var.getClass();
        switch (b) {
            case 0:
                break;
        }
        return i410Var.f(vmhVar, sc20Var);
    }
}
