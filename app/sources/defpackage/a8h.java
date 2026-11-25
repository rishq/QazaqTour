package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a8h {
    public final fc8 a;
    public final List b;

    public a8h(fc8 fc8Var, List list) {
        this.a = fc8Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8h)) {
            return false;
        }
        a8h a8hVar = (a8h) obj;
        return this.a.equals(a8hVar.a) && this.b.equals(a8hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "JoinModelAreaDownloadRequest(areaDownloadRequest=" + this.a + ", trails=" + this.b + ")";
    }
}
