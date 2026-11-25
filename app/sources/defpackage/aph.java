package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aph {
    public final tfg a;
    public final dm9 b;

    public aph(tfg tfgVar, dm9 dm9Var) {
        this.a = tfgVar;
        this.b = dm9Var;
    }

    public static aph a(aph aphVar, tfg tfgVar, dm9 dm9Var, int i) {
        if ((i & 1) != 0) {
            tfgVar = aphVar.a;
        }
        if ((i & 2) != 0) {
            dm9Var = aphVar.b;
        }
        aphVar.getClass();
        return new aph(tfgVar, dm9Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aph)) {
            return false;
        }
        aph aphVar = (aph) obj;
        return this.a.equals(aphVar.a) && this.b == aphVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        dm9 dm9Var = this.b;
        return iHashCode + (dm9Var == null ? 0 : dm9Var.hashCode());
    }

    public final String toString() {
        return "LandmarkLensDownloadAreaListViewState(items=" + this.a + ", errorSnackBar=" + this.b + ")";
    }
}
