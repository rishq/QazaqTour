package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yxt implements ayt {
    public final byt a;
    public final c2n b;

    public yxt(byt bytVar, c2n c2nVar) {
        bytVar.getClass();
        this.a = bytVar;
        this.b = c2nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxt)) {
            return false;
        }
        yxt yxtVar = (yxt) obj;
        return this.a == yxtVar.a && this.b.equals(yxtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Failure(stage=" + this.a + ", error=" + this.b + ")";
    }
}
