package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ne1 implements pe1 {
    public final hjd a;

    public ne1(hjd hjdVar) {
        this.a = hjdVar;
    }

    @Override // defpackage.pe1
    public final double a() {
        return this.a.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ne1) && this.a.equals(((ne1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(animation=" + this.a + ")";
    }
}
