package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qxq implements sxq {
    public final wm9 a;
    public final cpy b;
    public final nxq c;

    public qxq(wm9 wm9Var) {
        bpy bpyVar = wm9Var.b;
        bpyVar.getClass();
        this.a = wm9Var;
        this.b = bpyVar;
        this.c = lxq.a;
    }

    @Override // defpackage.sxq
    public final nxq a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxq)) {
            return false;
        }
        qxq qxqVar = (qxq) obj;
        return this.a.equals(qxqVar.a) && this.b.equals(qxqVar.b) && this.c.equals(qxqVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Download(downloadButtonViewState=" + this.a + ", text=" + this.b + ", action=" + this.c + ")";
    }
}
