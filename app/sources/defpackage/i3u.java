package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i3u implements fhm {
    public final f40 b;

    public i3u(f40 f40Var) {
        this.b = f40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i3u) && this.b.equals(((i3u) obj).b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b.a);
    }

    public final String toString() {
        return "CalculatedRouteDownloaded(rowId=" + this.b + ")";
    }
}
