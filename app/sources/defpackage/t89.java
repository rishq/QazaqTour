package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t89 implements v89 {
    public final x8g a;

    public t89(x8g x8gVar) {
        this.a = x8gVar;
    }

    @Override // defpackage.v89
    public final cpy a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t89) && this.a.equals(((t89) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return "Image(icon=" + this.a + ", visibleValueLabel=null, accessibleLabel=null)";
    }
}
