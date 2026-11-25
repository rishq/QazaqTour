package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uxk extends aij {
    public final oyk b;

    public uxk(oyk oykVar) {
        oykVar.getClass();
        this.b = oykVar;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        return new pj(this.b.getAnalyticsValue$memories_ui(), cykVar.a, cykVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uxk) && this.b == ((uxk) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ActivityRecapExitButtonTapped(lastPageSeen=" + this.b + ")";
    }
}
