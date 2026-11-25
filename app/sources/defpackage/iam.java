package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iam {
    public final tfg a;
    public final eam b;
    public final tfg c;
    public final ham d;

    public iam(tfg tfgVar, eam eamVar, tfg tfgVar2, ham hamVar) {
        this.a = tfgVar;
        this.b = eamVar;
        this.c = tfgVar2;
        this.d = hamVar;
    }

    public static iam a(iam iamVar, tfg tfgVar, eam eamVar, tfg tfgVar2, ham hamVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = iamVar.a;
        }
        if ((i & 2) != 0) {
            eamVar = iamVar.b;
        }
        if ((i & 4) != 0) {
            tfgVar2 = iamVar.c;
        }
        if ((i & 8) != 0) {
            hamVar = iamVar.d;
        }
        iamVar.getClass();
        return new iam(tfgVar, eamVar, tfgVar2, hamVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iam)) {
            return false;
        }
        iam iamVar = (iam) obj;
        return this.a.equals(iamVar.a) && Intrinsics.f(this.b, iamVar.b) && this.c.equals(iamVar.c) && Intrinsics.f(this.d, iamVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        eam eamVar = this.b;
        int iB = fbu.b((iHashCode + (eamVar == null ? 0 : eamVar.hashCode())) * 31, 31, this.c.b);
        ham hamVar = this.d;
        return iB + (hamVar != null ? hamVar.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorDebugViewState(cueMarkers=" + this.a + ", currentSegment=" + this.b + ", rawGps=" + this.c + ", session=" + this.d + ")";
    }
}
