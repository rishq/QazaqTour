package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ri9 implements si9 {
    public final short b;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public ri9(long j) {
        this.b = (int) j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ri9) && ((long) this.b) == ((long) ((ri9) obj).b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.j(this.b, "HideAfterInMillis(millis=", ")");
    }
}
