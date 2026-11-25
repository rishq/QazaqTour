package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class pcs extends tcs {
    public static final ocs Companion = new ocs();
    public final long c;

    public /* synthetic */ pcs(int i, long j) {
        if (1 == (i & 1)) {
            this.c = j;
        } else {
            waj.j0(i, 1, ncs.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pcs) && this.c == ((pcs) obj).c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c);
    }

    public final String toString() {
        return d6e.j(this.c, "byRemoteId(remoteId=", ")");
    }

    public pcs(long j) {
        this.c = j;
    }
}
