package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bei extends iym {
    public final long o;

    public bei(long j) {
        this.o = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bei) && v30.b(this.o, ((bei) obj).o);
    }

    public final int hashCode() {
        return Long.hashCode(this.o);
    }

    public final String toString() {
        return d6e.B("LinkedTrail(trailRemoteId=", v30.d(this.o), ")");
    }
}
