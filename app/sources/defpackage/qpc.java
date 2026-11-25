package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qpc extends xpc {
    public final long b;
    public final ki6 c;

    public qpc(long j, ki6 ki6Var) {
        super(j);
        this.b = j;
        this.c = ki6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpc)) {
            return false;
        }
        qpc qpcVar = (qpc) obj;
        return this.b == qpcVar.b && this.c.equals(qpcVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "SingleContentCardModel(id=" + this.b + ", contentUiModel=" + this.c + ")";
    }
}
