package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gc0 extends tc0 {
    public final boolean b;

    public gc0(boolean z) {
        super(Boolean.valueOf(z));
        this.b = z;
    }

    @Override // defpackage.tc0
    public final Object a() {
        return Boolean.valueOf(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gc0) && this.b == ((gc0) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b);
    }
}
