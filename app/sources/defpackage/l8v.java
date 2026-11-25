package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l8v implements m8v {
    public final long a;

    public l8v(long j) {
        this.a = j;
    }

    @Override // defpackage.n8v
    public final p3h b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l8v) && this.a == ((l8v) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "Save(trailId=", ")");
    }
}
