package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t1y {
    public final i1y a;
    public final z1y b;
    public final int c;
    public final int d;

    public t1y(i1y i1yVar, z1y z1yVar, int i, int i2) {
        i1yVar.getClass();
        z1yVar.getClass();
        this.a = i1yVar;
        this.b = z1yVar;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1y)) {
            return false;
        }
        t1y t1yVar = (t1y) obj;
        return this.a == t1yVar.a && this.b == t1yVar.b && this.c == t1yVar.c && this.d == t1yVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(0, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncTaskWorkerProgress(taskName=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", remainingItems=0, attemptsWithoutProgress=");
        return rr4.g(this.c, this.d, ", consecutiveFailures=", ")", sb);
    }
}
