package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u7i {
    public final m7i a;
    public final k7i b;
    public final fi9 c;
    public final zf5 d;

    public u7i(m7i m7iVar, k7i k7iVar, fi9 fi9Var, m7h m7hVar) {
        m7iVar.getClass();
        k7iVar.getClass();
        this.a = m7iVar;
        this.b = k7iVar;
        this.c = fi9Var;
        zf5 zf5Var = new zf5(this, m7hVar, (byte) 1);
        this.d = zf5Var;
        if (m7iVar.b() != k7i.DESTROYED) {
            m7iVar.a(zf5Var);
        } else {
            m7hVar.a(null);
            a();
        }
    }

    public final void a() {
        this.a.c(this.d);
        fi9 fi9Var = this.c;
        fi9Var.b = true;
        fi9Var.a();
    }
}
