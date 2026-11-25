package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qpz implements oqz {
    public final MapIdentifier a;
    public final qc00 b;

    public qpz(MapIdentifier mapIdentifier, qc00 qc00Var) {
        qc00Var.getClass();
        this.a = mapIdentifier;
        this.b = qc00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpz)) {
            return false;
        }
        qpz qpzVar = (qpz) obj;
        return this.a.equals(qpzVar.a) && this.b == qpzVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DownloadClick(mapIdentifier=" + this.a + ", ctaText=" + this.b + ")";
    }
}
