package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qho extends rho {
    public final qlo a;
    public final ArrayList b;

    public qho(qlo qloVar, ArrayList arrayList) {
        this.a = qloVar;
        this.b = arrayList;
    }

    @Override // defpackage.rho
    public final qlo a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qho)) {
            return false;
        }
        qho qhoVar = (qho) obj;
        return this.a == qhoVar.a && this.b.equals(qhoVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OverlayValueLegendDomainModel(overlayType=" + this.a + ", entries=" + this.b + ")";
    }
}
