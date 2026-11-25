package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jzl extends f0m {
    public final trm b;
    public final trm c;
    public final trm d;

    public jzl(trm trmVar, trm trmVar2, trm trmVar3) {
        this.b = trmVar;
        this.c = trmVar2;
        this.d = trmVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jzl)) {
            return false;
        }
        jzl jzlVar = (jzl) obj;
        return this.b == jzlVar.b && this.c == jzlVar.c && this.d == jzlVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ShowDirectionsDialog(onPositiveClicked=" + this.b + ", onNegativeClicked=" + this.c + ", onDismissRequested=" + this.d + ")";
    }
}
