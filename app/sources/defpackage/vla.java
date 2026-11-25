package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vla {
    public static final ula Companion = new ula();
    public final boolean a;

    public /* synthetic */ vla(int i, boolean z) {
        if (1 == (i & 1)) {
            this.a = z;
        } else {
            waj.j0(i, 1, tla.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vla) && this.a == ((vla) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("Response(eligible=", ")", this.a);
    }
}
