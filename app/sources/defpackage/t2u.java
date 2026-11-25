package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class t2u {
    public static final s2u Companion = new s2u();
    public final int a;

    public /* synthetic */ t2u(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            waj.j0(i, 1, r2u.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t2u) && this.a == ((t2u) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "MetadataResponseApiModel(itemCount=", ")");
    }
}
