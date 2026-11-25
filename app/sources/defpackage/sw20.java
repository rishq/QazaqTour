package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sw20 {
    public static final rw20 Companion = new rw20();
    public final boolean a;

    public /* synthetic */ sw20(int i, boolean z) {
        if (1 == (i & 1)) {
            this.a = z;
        } else {
            waj.j0(i, 1, qw20.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sw20) && this.a == ((sw20) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("WearSchemaSimpleAuthUpdate(isAuthenticated=", ")", this.a);
    }

    public sw20(boolean z) {
        this.a = z;
    }
}
