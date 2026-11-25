package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qiz {
    public final boolean a;

    public qiz(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qiz) && this.a == ((qiz) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.b(Boolean.hashCode(this.a) * 31, 31, false);
    }

    public final String toString() {
        return rr4.n("Flags(isMetric=", ", editMode=false, forExploreListPage=false)", this.a);
    }
}
