package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jz0 extends tc0 {
    public final long b;

    public jz0(long j) {
        super(Long.valueOf(j));
        this.b = j;
    }

    @Override // defpackage.tc0
    public final Object a() {
        return Long.valueOf(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jz0) && this.b == ((jz0) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b);
    }
}
