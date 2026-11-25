package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1x implements q1x {
    public final d1x a;

    public n1x(d1x d1xVar) {
        this.a = d1xVar;
    }

    @Override // defpackage.q1x
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n1x) && this.a.equals(((n1x) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Individual(stampShareItem=" + this.a + ", hasTransparency=true)";
    }
}
