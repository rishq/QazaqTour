package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a550 implements j850 {
    public final j850[] a;

    public a550(j850... j850VarArr) {
        this.a = j850VarArr;
    }

    @Override // defpackage.j850
    public final ud50 d(Class cls) {
        for (int i = 0; i < 2; i++) {
            j850 j850Var = this.a[i];
            if (j850Var.e(cls)) {
                return j850Var.d(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.j850
    public final boolean e(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].e(cls)) {
                return true;
            }
        }
        return false;
    }
}
