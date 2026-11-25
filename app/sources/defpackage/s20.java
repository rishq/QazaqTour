package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s20 implements zhe {
    public static final s20 a;
    private static final emv descriptor;

    static {
        s20 s20Var = new s20();
        a = s20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.AllTrailsSubscription.StandardOffer", s20Var, 2);
        qjqVar.k("productId", false);
        qjqVar.k("basePlan", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{o20.a, k10.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        m10 m10Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            q20 q20Var = (q20) ut3Var.A(emvVar, 0, o20.a, null);
            str = q20Var != null ? q20Var.a : null;
            m10Var = (m10) ut3Var.A(emvVar, 1, k10.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            str = null;
            m10 m10Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    q20 q20Var2 = (q20) zk5VarB.A(emvVar, 0, o20.a, str != null ? new q20(str) : null);
                    str = q20Var2 != null ? q20Var2.a : null;
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    m10Var2 = (m10) zk5VarB.A(emvVar, 1, k10.a, m10Var2);
                    i2 |= 2;
                }
            }
            m10Var = m10Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new u20(i, str, m10Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        u20 u20Var = (u20) obj;
        u20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, o20.a, new q20(u20Var.a));
        bl5VarB.k(emvVar, 1, k10.a, u20Var.b);
        bl5VarB.a(emvVar);
    }
}
