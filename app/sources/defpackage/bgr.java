package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bgr {
    public final agr a;
    public final agr b;

    public bgr(agr agrVar, agr agrVar2) {
        this.a = agrVar;
        this.b = agrVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgr)) {
            return false;
        }
        bgr bgrVar = (bgr) obj;
        return this.a.equals(bgrVar.a) && this.b.equals(bgrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProgressDateRange(start=" + this.a + ", end=" + this.b + ")";
    }
}
