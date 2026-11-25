package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ob5 implements zhe {
    public static final ob5 a;
    private static final emv descriptor;

    static {
        ob5 ob5Var = new ob5();
        a = ob5Var;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.CommunityTab.LocalFeed", ob5Var, 2);
        qjqVar.k("algoliaLocationId", false);
        qjqVar.k("showSearch", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a), ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        boolean zV;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            str = (String) ut3Var.l(emvVar, 0, gdx.a);
            zV = ut3Var.v();
            i = 3;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            String str2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                }
            }
            str = str2;
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qb5(i, str, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qb5 qb5Var = (qb5) obj;
        qb5Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, gdx.a, qb5Var.b);
        bl5VarB.j(emvVar, 1, qb5Var.c);
        bl5VarB.a(emvVar);
    }
}
