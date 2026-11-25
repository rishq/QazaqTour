package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class du1 implements zhe {
    public static final du1 a;
    private static final emv descriptor;

    static {
        du1 du1Var = new du1();
        a = du1Var;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.model.ArFinderLandmarkResponseApiModel.BoundingBox", du1Var, 4);
        qjqVar.k("northWest", false);
        qjqVar.k("southEast", false);
        qjqVar.k("northEast", false);
        qjqVar.k("southWest", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        fu1 fu1Var = fu1.a;
        return new egh[]{cn3.V(fu1Var), cn3.V(fu1Var), cn3.V(fu1Var), cn3.V(fu1Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hu1 hu1Var;
        int i;
        hu1 hu1Var2;
        hu1 hu1Var3;
        hu1 hu1Var4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            fu1 fu1Var = fu1.a;
            ut3 ut3Var = (ut3) zk5VarB;
            hu1 hu1Var5 = (hu1) ut3Var.l(emvVar, 0, fu1Var);
            hu1 hu1Var6 = (hu1) ut3Var.l(emvVar, 1, fu1Var);
            hu1 hu1Var7 = (hu1) ut3Var.l(emvVar, 2, fu1Var);
            hu1Var = (hu1) ut3Var.l(emvVar, 3, fu1Var);
            i = 15;
            hu1Var2 = hu1Var7;
            hu1Var3 = hu1Var6;
            hu1Var4 = hu1Var5;
        } else {
            hu1 hu1Var8 = null;
            hu1 hu1Var9 = null;
            hu1 hu1Var10 = null;
            hu1 hu1Var11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    hu1Var11 = (hu1) zk5VarB.l(emvVar, 0, fu1.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    hu1Var10 = (hu1) zk5VarB.l(emvVar, 1, fu1.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    hu1Var9 = (hu1) zk5VarB.l(emvVar, 2, fu1.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    hu1Var8 = (hu1) zk5VarB.l(emvVar, 3, fu1.a);
                    i2 |= 8;
                }
            }
            hu1Var = hu1Var8;
            i = i2;
            hu1Var2 = hu1Var9;
            hu1Var3 = hu1Var10;
            hu1Var4 = hu1Var11;
        }
        zk5VarB.a(emvVar);
        return new iu1(i, hu1Var4, hu1Var3, hu1Var2, hu1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iu1 iu1Var = (iu1) obj;
        iu1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        fu1 fu1Var = fu1.a;
        bl5VarB.q(emvVar, 0, fu1Var, iu1Var.a);
        bl5VarB.q(emvVar, 1, fu1Var, iu1Var.b);
        bl5VarB.q(emvVar, 2, fu1Var, iu1Var.c);
        bl5VarB.q(emvVar, 3, fu1Var, iu1Var.d);
        bl5VarB.a(emvVar);
    }
}
