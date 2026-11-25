package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ets implements zhe {
    public static final ets a;
    private static final emv descriptor;

    static {
        ets etsVar = new ets();
        a = etsVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.rei.ReiMembershipState.Ineligible", etsVar, 1);
        qjqVar.k("memberId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            strB = ((ut3) zk5VarB).B();
        } else {
            int i2 = 0;
            boolean z = true;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 = 1;
                }
            }
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gts(i, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gts gtsVar = (gts) obj;
        gtsVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, gtsVar.a);
        bl5VarB.a(emvVar);
    }
}
