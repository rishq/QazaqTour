package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tie implements zhe {
    public static final tie a;
    private static final emv descriptor;

    static {
        tie tieVar = new tie();
        a = tieVar;
        qjq qjqVar = new qjq("com.alltrails.base.units.geodetic.GeoCoordinate", tieVar, 3);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("altitudeHAE", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(l3l.a);
        ot8 ot8Var = ot8.a;
        return new egh[]{ot8Var, ot8Var, eghVarV};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qt8 qt8Var;
        n3l n3lVar;
        int i;
        qt8 qt8Var2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ot8 ot8Var = ot8.a;
            ut3 ut3Var = (ut3) zk5VarB;
            qt8Var2 = (qt8) ut3Var.A(emvVar, 0, ot8Var, null);
            qt8Var = (qt8) ut3Var.A(emvVar, 1, ot8Var, null);
            n3lVar = (n3l) ut3Var.l(emvVar, 2, l3l.a);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            qt8Var = null;
            n3l n3lVar2 = null;
            qt8 qt8Var3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    qt8Var3 = (qt8) zk5VarB.A(emvVar, 0, ot8.a, qt8Var3);
                    i2 |= 1;
                } else if (iY == 1) {
                    qt8Var = (qt8) zk5VarB.A(emvVar, 1, ot8.a, qt8Var);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    n3lVar2 = (n3l) zk5VarB.l(emvVar, 2, l3l.a);
                    i2 |= 4;
                }
            }
            n3lVar = n3lVar2;
            i = i2;
            qt8Var2 = qt8Var3;
        }
        zk5VarB.a(emvVar);
        return new vie(i, qt8Var2, qt8Var, n3lVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vie vieVar = (vie) obj;
        vieVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        ot8 ot8Var = ot8.a;
        double d = vieVar.b;
        n3l n3lVar = vieVar.d;
        bl5VarB.k(emvVar, 0, ot8Var, new qt8(d));
        bl5VarB.k(emvVar, 1, ot8Var, new qt8(vieVar.c));
        if (bl5VarB.e(emvVar) || n3lVar != null) {
            bl5VarB.q(emvVar, 2, l3l.a, n3lVar);
        }
        bl5VarB.a(emvVar);
    }
}
