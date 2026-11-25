package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hw00 implements ow00 {
    public final long a;
    public final long b;

    public hw00(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw00)) {
            return false;
        }
        hw00 hw00Var = (hw00) obj;
        return j220.b(this.a, hw00Var.a) && l220.b(this.b, hw00Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("NavigateToListDetails(listLocalId=", j220.c(this.a), ", listRemoteId=", l220.d(this.b), ")");
    }
}
