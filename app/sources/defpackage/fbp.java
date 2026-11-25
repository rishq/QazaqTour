package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fbp implements ibp {
    public final php a;

    public fbp(php phpVar) {
        this.a = phpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fbp) && this.a.equals(((fbp) obj).a);
    }

    @Override // defpackage.ibp
    public final php f() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Complete(parkParameters=" + this.a + ")";
    }
}
