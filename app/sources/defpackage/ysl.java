package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ysl extends zsl {
    public static final xsl Companion = new xsl();
    public final boolean b;

    public /* synthetic */ ysl(int i, boolean z) {
        if (1 == (i & 1)) {
            this.b = z;
        } else {
            waj.j0(i, 1, wsl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ysl) && this.b == ((ysl) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("Following(search=", ")", this.b);
    }

    public ysl(boolean z) {
        this.b = z;
    }
}
