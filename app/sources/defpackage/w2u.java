package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class w2u {
    public static final v2u Companion = new v2u();
    public final long a;

    public /* synthetic */ w2u(int i, long j) {
        if (1 == (i & 1)) {
            this.a = j;
        } else {
            waj.j0(i, 1, u2u.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w2u) && this.a == ((w2u) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "PhotoResponseApiModel(id=", ")");
    }
}
