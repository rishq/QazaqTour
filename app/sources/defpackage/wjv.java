package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wjv {
    public static final wjv b = new wjv(ljv.b);
    public final jk4 a;

    public wjv(jk4 jk4Var) {
        this.a = jk4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wjv) && this.a.equals(((wjv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SendToCorosViewState(screen=" + this.a + ")";
    }
}
