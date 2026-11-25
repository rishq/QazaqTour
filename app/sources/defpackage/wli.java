package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wli {
    public final rli a;
    public final j020 b;

    public wli(rli rliVar, j020 j020Var) {
        this.a = rliVar;
        this.b = j020Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wli)) {
            return false;
        }
        wli wliVar = (wli) obj;
        return this.a.equals(wliVar.a) && this.b.equals(wliVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomListWithDomain(uiModel=" + this.a + ", domain=" + this.b + ")";
    }
}
