package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fj6 implements ej6 {
    public final zl8 a;

    public final boolean equals(Object obj) {
        if (obj instanceof fj6) {
            return this.a == ((fj6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.a;
    }
}
