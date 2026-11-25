package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class paf extends taf {
    public final zbf a;
    public final int b;

    public paf(zbf zbfVar, int i) {
        zbfVar.getClass();
        this.a = zbfVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof paf)) {
            return false;
        }
        paf pafVar = (paf) obj;
        return this.a == pafVar.a && this.b == pafVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Main(sectionType=" + this.a + ", sectionIndex=" + this.b + ")";
    }
}
