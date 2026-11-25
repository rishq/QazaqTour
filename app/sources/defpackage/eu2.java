package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eu2 extends dxm {
    public final cxm a;
    public final bxm b;

    public eu2(cxm cxmVar, bxm bxmVar) {
        this.a = cxmVar;
        this.b = bxmVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dxm) {
            dxm dxmVar = (dxm) obj;
            cxm cxmVar = this.a;
            if (cxmVar != null ? cxmVar.equals(((eu2) dxmVar).a) : ((eu2) dxmVar).a == null) {
                bxm bxmVar = this.b;
                if (bxmVar != null ? bxmVar.equals(((eu2) dxmVar).b) : ((eu2) dxmVar).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        cxm cxmVar = this.a;
        int iHashCode = ((cxmVar == null ? 0 : cxmVar.hashCode()) ^ 1000003) * 1000003;
        bxm bxmVar = this.b;
        return iHashCode ^ (bxmVar != null ? bxmVar.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
