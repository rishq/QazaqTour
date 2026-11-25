package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rgp implements ehp {
    public final boolean a;

    public rgp(boolean z) {
        this.a = z;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rgp) && this.a == ((rgp) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("Divider(shouldIncludePadding=", ")", this.a);
    }
}
