package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nnu implements p73 {
    public final umu b;
    public final tfg c;
    public final anu d;
    public final boolean e;
    public final iap f;

    public nnu(umu umuVar, tfg tfgVar, anu anuVar, boolean z, iap iapVar) {
        this.b = umuVar;
        this.c = tfgVar;
        this.d = anuVar;
        this.e = z;
        this.f = iapVar;
    }

    public static nnu c(nnu nnuVar, umu umuVar, tfg tfgVar, anu anuVar, iap iapVar, int i) {
        if ((i & 1) != 0) {
            umuVar = nnuVar.b;
        }
        umu umuVar2 = umuVar;
        if ((i & 2) != 0) {
            tfgVar = nnuVar.c;
        }
        tfg tfgVar2 = tfgVar;
        if ((i & 4) != 0) {
            anuVar = nnuVar.d;
        }
        anu anuVar2 = anuVar;
        boolean z = (i & 8) != 0 ? nnuVar.e : false;
        if ((i & 16) != 0) {
            iapVar = nnuVar.f;
        }
        nnuVar.getClass();
        return new nnu(umuVar2, tfgVar2, anuVar2, z, iapVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nnu)) {
            return false;
        }
        nnu nnuVar = (nnu) obj;
        return this.b.equals(nnuVar.b) && this.c.equals(nnuVar.c) && this.d.equals(nnuVar.d) && this.e == nnuVar.e && this.f.equals(nnuVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b((this.d.hashCode() + fbu.b(this.b.hashCode() * 31, 31, this.c.b)) * 31, 31, this.e);
    }

    public final String toString() {
        return "SavedParksViewState(search=" + this.b + ", parks=" + this.c + ", upsellState=" + this.d + ", loading=" + this.e + ", dialog=" + this.f + ")";
    }
}
