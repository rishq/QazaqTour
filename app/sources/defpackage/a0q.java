package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a0q {
    public final long a;

    public /* synthetic */ a0q(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0q) {
            return this.a == ((a0q) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "Id(value=", ")");
    }
}
