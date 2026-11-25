package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qja implements zhe {
    public static final qja a;
    private static final emv descriptor;

    static {
        qja qjaVar = new qja();
        a = qjaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.yearinreview.data.service.EndpointReelsActive.Response.Reel", qjaVar, 2);
        qjqVar.k("reelId", false);
        qjqVar.k("entryCard", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, kja.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mja mjaVar;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            mjaVar = (mja) ut3Var.A(emvVar, 1, kja.a, null);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            mja mjaVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    mjaVar2 = (mja) zk5VarB.A(emvVar, 1, kja.a, mjaVar2);
                    i2 |= 2;
                }
            }
            mjaVar = mjaVar2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new sja(i, strB, mjaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        sja sjaVar = (sja) obj;
        sjaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, sjaVar.a);
        bl5VarB.k(emvVar, 1, kja.a, sjaVar.b);
        bl5VarB.a(emvVar);
    }
}
