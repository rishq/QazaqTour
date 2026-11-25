package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sqq implements tqq {
    public final long a;
    public final hqq b;

    public sqq(long j, hqq hqqVar) {
        this.a = j;
        this.b = hqqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqq)) {
            return false;
        }
        sqq sqqVar = (sqq) obj;
        return ulq.b(this.a, sqqVar.a) && this.b.equals(sqqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SelectPoi(id=" + ulq.c(this.a) + ", source=" + this.b + ")";
    }
}
