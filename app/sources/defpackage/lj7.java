package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lj7 implements qj7 {
    public final oxt a;
    public final boolean b;

    public lj7(oxt oxtVar, boolean z) {
        this.a = oxtVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj7)) {
            return false;
        }
        lj7 lj7Var = (lj7) obj;
        return this.a == lj7Var.a && this.b == lj7Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RouteAssistantShareFeedback(routeAssistantFeedbackType=" + this.a + ", wasHelpful=" + this.b + ")";
    }
}
