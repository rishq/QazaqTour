package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bur implements eur {
    public final StringBuilder b;
    public boolean c;

    public bur() {
        this.b = new StringBuilder();
        this.c = false;
    }

    public lxy a(lxy lxyVar, ns5 ns5Var, int i) {
        lxy lxyVar2 = q0z.a;
        if (!(lxyVar instanceof n0z) && !(lxyVar instanceof o0z) && !(lxyVar instanceof p0z)) {
            this.c = false;
            return c(ns5Var, i);
        }
        lxy lxyVarC = c(ns5Var, i);
        if (!this.c) {
            this.c = true;
        }
        return lxyVarC;
    }

    @Override // defpackage.eur
    public void b(dur durVar, int i) {
        boolean z = this.c;
        StringBuilder sb = this.b;
        if (z) {
            this.c = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public lxy c(ns5 ns5Var, int i) {
        lxy k0zVar;
        StringBuilder sb = this.b;
        if (sb.length() <= 0) {
            return null;
        }
        if (this.c) {
            ecw ecwVarJ = ((ecw) ns5Var).j(i);
            String string = sb.toString();
            lxy lxyVar = q0z.a;
            k0zVar = new o0z(ecwVarJ, string);
        } else {
            ecw ecwVarJ2 = ((ecw) ns5Var).j(i);
            String string2 = sb.toString();
            lxy lxyVar2 = q0z.a;
            k0zVar = new k0z(ecwVarJ2, string2);
        }
        sb.setLength(0);
        return k0zVar;
    }

    public bur(StringBuilder sb) {
        this.b = sb;
        this.c = true;
    }
}
