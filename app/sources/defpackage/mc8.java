package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mc8 implements uc8 {
    public final long a;

    public mc8(long j) {
        this.a = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        id8 id8Var = ed8Var.b;
        khg.x0(id8Var.a, false, true, new bz0((Object) id8Var, this.a, (byte) 3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mc8) && this.a == ((mc8) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "DeleteExpiredLogs(cutoffTimestamp=", ")");
    }
}
