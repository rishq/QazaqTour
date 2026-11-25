package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class k2i extends m4n {
    public Object e;

    @Override // defpackage.m4n
    public final String a(String str) {
        z();
        return super.a(str);
    }

    @Override // defpackage.m4n
    public final String c(String str) {
        if (this.e instanceof ob2) {
            return super.c(str);
        }
        return o().equals(str) ? (String) this.e : "";
    }

    @Override // defpackage.m4n
    public final ob2 d() {
        z();
        return (ob2) this.e;
    }

    @Override // defpackage.m4n
    public final m4n h(m4n m4nVar) {
        k2i k2iVar = (k2i) super.h(m4nVar);
        Object obj = this.e;
        if (obj instanceof ob2) {
            k2iVar.e = ((ob2) obj).clone();
        }
        return k2iVar;
    }

    @Override // defpackage.m4n
    public final boolean l() {
        return this.e instanceof ob2;
    }

    public final k2i x(String str, String str2) {
        if (!(this.e instanceof ob2) && str.equals("#doctype")) {
            this.e = str2;
            return this;
        }
        z();
        m4n m4nVarW = w();
        sk9 sk9Var = m4nVarW instanceof sk9 ? (sk9) m4nVarW : null;
        if (sk9Var == null || sk9Var.l == null) {
            new ixy();
            new hxy();
            new g0a(0, (byte) 1);
        }
        String strK = syi.K(str.trim());
        ob2 ob2VarD = d();
        int iS = ob2VarD.s(strK);
        if (iS == -1) {
            ob2VarD.d(strK, str2);
            return this;
        }
        ob2VarD.d[iS] = str2;
        if (!ob2VarD.c[iS].equals(strK)) {
            ob2VarD.c[iS] = strK;
        }
        return this;
    }

    public final String y() {
        return c(o());
    }

    public final void z() {
        Object obj = this.e;
        if (obj instanceof ob2) {
            return;
        }
        ob2 ob2Var = new ob2();
        this.e = ob2Var;
        if (obj != null) {
            ob2Var.v(o(), (String) obj);
        }
    }
}
