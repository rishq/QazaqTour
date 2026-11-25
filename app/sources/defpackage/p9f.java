package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p9f {
    public final zbf a;
    public final tfg b;

    public p9f(zbf zbfVar, tfg tfgVar) {
        this.a = zbfVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9f)) {
            return false;
        }
        p9f p9fVar = (p9f) obj;
        return this.a == p9fVar.a && this.b.equals(p9fVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GuideContentSectionViewState(sectionType=" + this.a + ", subsections=" + this.b + ")";
    }
}
