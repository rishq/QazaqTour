package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k8g extends cm60 {
    public final x8g x;

    public k8g(x8g x8gVar) {
        this.x = x8gVar;
        if (x8gVar instanceof w8g) {
            return;
        }
        k530.l("CustomIconSource.IconSource must be an instance of IconSource.Custom");
        throw null;
    }

    public final x8g V() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k8g) && this.x.equals(((k8g) obj).x);
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return "IconSource(iconSource=" + this.x + ")";
    }
}
