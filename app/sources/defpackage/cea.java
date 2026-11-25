package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class cea {
    public static final bea Companion = new bea();
    public final long a;

    public /* synthetic */ cea(int i, long j) {
        if (1 == (i & 1)) {
            this.a = j;
        } else {
            waj.j0(i, 1, aea.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cea) && this.a == ((cea) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "Request(atMapId=", ")");
    }

    public cea(long j) {
        this.a = j;
    }
}
