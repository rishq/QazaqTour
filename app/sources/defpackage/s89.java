package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s89 implements v89 {
    public final qf1 a;

    public s89(qf1 qf1Var) {
        this.a = qf1Var;
    }

    @Override // defpackage.v89
    public final cpy a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s89) && this.a.equals(((s89) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return "AnnotatedLabel(stat=" + this.a + ", visibleValueLabel=null, accessibleLabel=null)";
    }
}
