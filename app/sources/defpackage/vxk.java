package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vxk extends aij {
    public final oyk b;

    public vxk(oyk oykVar) {
        this.b = oykVar;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        Double dValueOf = Double.valueOf(cykVar.c);
        Long lValueOf = Long.valueOf(cykVar.e);
        Long lValueOf2 = Long.valueOf(cykVar.d);
        ed0 ed0Var = cykVar.o;
        Boolean boolValueOf = Boolean.valueOf(cykVar.k);
        String str = cykVar.m;
        oyk oykVar = this.b;
        return new wyv(dValueOf, lValueOf, lValueOf2, ed0Var, null, null, null, null, boolValueOf, str, null, oykVar != null ? oykVar.getAnalyticsValue$memories_ui() : null, cykVar.a, null, cykVar.p, 168912);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vxk) && this.b == ((vxk) obj).b;
    }

    public final int hashCode() {
        oyk oykVar = this.b;
        if (oykVar == null) {
            return 0;
        }
        return oykVar.hashCode();
    }

    public final String toString() {
        return "ActivityRecapShareClick(lastPageSeen=" + this.b + ")";
    }
}
