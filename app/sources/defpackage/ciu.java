package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ciu implements diu {
    public final long a;
    public final long b;

    public ciu(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ciu)) {
            return false;
        }
        ciu ciuVar = (ciu) obj;
        return b120.a(this.a, ciuVar.a) && j220.b(this.b, ciuVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("Save(listItemRemoteId=", b120.b(this.a), ", listLocalId=", j220.c(this.b), ")");
    }

    public /* synthetic */ ciu(long j, int i, long j2) {
        this(j, j2);
    }
}
