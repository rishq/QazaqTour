package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fek {
    public static final fek c = new fek(0, eek.e);
    public final int a;
    public final eek b;

    public fek(int i, eek eekVar) {
        this.a = i;
        this.b = eekVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fek)) {
            return false;
        }
        fek fekVar = (fek) obj;
        return this.a == fekVar.a && this.b.equals(fekVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "InternalMapBoundInsets(universalPaddingPx=" + this.a + ", insets=" + this.b + ")";
    }
}
