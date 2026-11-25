package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nlu implements rlu {
    public final long a;

    public nlu(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nlu) && b40.c.m32equalsimpl0(this.a, ((nlu) obj).a);
    }

    public final int hashCode() {
        return b40.c.m33hashCodeimpl(this.a);
    }

    public final String toString() {
        return d6e.B("Map(id=", b40.c.m34toStringimpl(this.a), ")");
    }
}
