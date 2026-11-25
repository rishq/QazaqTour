package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nkl implements zhe {
    public static final nkl a;
    private static final emv descriptor;

    static {
        nkl nklVar = new nkl();
        a = nklVar;
        qjq qjqVar = new qjq("com.qazaqtour.parks.passport.data.model.NationalParkBoundResponse", nklVar, 5);
        qjqVar.k("parkId", true);
        qjqVar.k("parkName", true);
        qjqVar.k("center", true);
        qjqVar.k("radiusMeters", true);
        qjqVar.k("assetName", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(w6p.a), cn3.V(ql9.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        Double d;
        String str;
        y6p y6pVar;
        String str2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            y6p y6pVar2 = (y6p) ut3Var.l(emvVar, 2, w6p.a);
            l = l2;
            d = (Double) ut3Var.l(emvVar, 3, ql9.a);
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            y6pVar = y6pVar2;
            str2 = str3;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Long l3 = null;
            Double d2 = null;
            String str4 = null;
            y6p y6pVar3 = null;
            String str5 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    y6pVar3 = (y6p) zk5VarB.l(emvVar, 2, w6p.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    d2 = (Double) zk5VarB.l(emvVar, 3, ql9.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i2 |= 16;
                }
            }
            l = l3;
            d = d2;
            str = str4;
            y6pVar = y6pVar3;
            str2 = str5;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pkl(i, l, str2, y6pVar, d, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pkl pklVar = (pkl) obj;
        pklVar.getClass();
        String str = pklVar.e;
        Double d = pklVar.d;
        y6p y6pVar = pklVar.c;
        String str2 = pklVar.b;
        Long l = pklVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || y6pVar != null) {
            bl5VarB.q(emvVar, 2, w6p.a, y6pVar);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 3, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
