package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bqn {
    public final long a;
    public final pun b;

    public bqn(long j, pun punVar) {
        punVar.getClass();
        this.a = j;
        this.b = punVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bqn)) {
            return false;
        }
        bqn bqnVar = (bqn) obj;
        return this.a == bqnVar.a && this.b == bqnVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ObservationMetadata(createdAtMillis=" + this.a + ", status=" + this.b + ")";
    }
}
