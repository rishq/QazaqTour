package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class iep implements mep {
    public static final hep Companion = new hep();
    public final long a;

    public /* synthetic */ iep(int i, long j) {
        if (1 == (i & 1)) {
            this.a = j;
        } else {
            waj.j0(i, 1, gep.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iep) && this.a == ((iep) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "Id(value=", ")");
    }

    public iep(long j) {
        this.a = j;
    }
}
