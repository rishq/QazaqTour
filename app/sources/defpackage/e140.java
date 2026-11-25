package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e140 implements r74 {
    public final r74 b;
    public final String c;

    public e140(r74 r74Var, String str) {
        this.b = r74Var;
        this.c = str;
    }

    @Override // defpackage.q74
    public final void b(t74 t74Var) {
        this.b.b(t74Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e140.class != obj.getClass()) {
            return false;
        }
        e140 e140Var = (e140) obj;
        if (this.b.equals(e140Var.b)) {
            return this.c.equals(e140Var.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
