package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v2r implements zhe {
    public static final v2r a;
    private static final emv descriptor;

    static {
        v2r v2rVar = new v2r();
        a = v2rVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.PremiumOffer.Standard", v2rVar, 1);
        qjqVar.k("productId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{o20.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        String str = null;
        if (zk5VarB instanceof q78) {
            q20 q20Var = (q20) ((ut3) zk5VarB).A(emvVar, 0, o20.a, null);
            if (q20Var != null) {
                str = q20Var.a;
            }
        } else {
            boolean z = true;
            int i2 = 0;
            String str2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    q20 q20Var2 = (q20) zk5VarB.A(emvVar, 0, o20.a, str2 != null ? new q20(str2) : null);
                    str2 = q20Var2 != null ? q20Var2.a : null;
                    i2 = 1;
                }
            }
            str = str2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new x2r(i, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x2r x2rVar = (x2r) obj;
        x2rVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, o20.a, new q20(x2rVar.a));
        bl5VarB.a(emvVar);
    }
}
