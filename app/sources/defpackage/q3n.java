package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class q3n {
    public static final p3n Companion = new p3n();
    public final boolean a;

    public /* synthetic */ q3n(int i, boolean z) {
        if (1 == (i & 1)) {
            this.a = z;
        } else {
            waj.j0(i, 1, o3n.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q3n) && this.a == ((q3n) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("NigelValidationConfigApiModel(enabled=", ")", this.a);
    }

    public q3n() {
        this.a = false;
    }
}
