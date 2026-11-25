package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class idg extends kdg {
    public final rbg a;
    public final y60 b;

    public idg(rbg rbgVar, y60 y60Var) {
        this.a = rbgVar;
        this.b = y60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idg)) {
            return false;
        }
        idg idgVar = (idg) obj;
        return this.a.equals(idgVar.a) && this.b.equals(idgVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Core(imageId=" + this.a + ", trailRemoteId=" + this.b + ")";
    }
}
