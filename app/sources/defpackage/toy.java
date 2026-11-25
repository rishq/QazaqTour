package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class toy extends cpy {
    public final vf1 a;

    public toy(vf1 vf1Var) {
        this.a = vf1Var;
    }

    public final vf1 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof toy) && this.a.equals(((toy) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Annotated(annotatedString=" + ((Object) this.a) + ")";
    }
}
