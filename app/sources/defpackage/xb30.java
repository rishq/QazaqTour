package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xb30 implements yb30 {
    public final uoy a;

    public xb30(uoy uoyVar) {
        this.a = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xb30) && this.a.equals(((xb30) obj).a);
    }

    @Override // defpackage.yb30
    public final cpy getLabel() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Text(label=" + this.a + ")";
    }
}
