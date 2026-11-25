package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aak implements zhe {
    public static final aak a;
    private static final emv descriptor;

    static {
        aak aakVar = new aak();
        a = aakVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.sections.data.model.MapSectionApiModel", aakVar, 6);
        qjqVar.k("startLocation", false);
        qjqVar.k("endLocation", false);
        qjqVar.k("difficulty", false);
        qjqVar.k("distanceMeters", false);
        qjqVar.k("accumulatedElevation", false);
        qjqVar.k("sectionType", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        fak fakVar = fak.a;
        gdx gdxVar = gdx.a;
        ql9 ql9Var = ql9.a;
        return new egh[]{fakVar, fakVar, gdxVar, ql9Var, ql9Var, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hak hakVar;
        String str;
        hak hakVar2;
        String strB;
        int i;
        double d;
        double d2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            fak fakVar = fak.a;
            ut3 ut3Var = (ut3) zk5VarB;
            hak hakVar3 = (hak) ut3Var.A(emvVar, 0, fakVar, null);
            hakVar = (hak) ut3Var.A(emvVar, 1, fakVar, null);
            String strB2 = ut3Var.B();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            str = strB2;
            hakVar2 = hakVar3;
            strB = ut3Var.B();
            i = 63;
            d = dS;
            d2 = dS2;
        } else {
            boolean z = true;
            int i2 = 0;
            hakVar = null;
            String strJ = null;
            double dG = 0.0d;
            double dG2 = 0.0d;
            String strJ2 = null;
            hak hakVar4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        hakVar4 = (hak) zk5VarB.A(emvVar, 0, fak.a, hakVar4);
                        i2 |= 1;
                        break;
                    case 1:
                        hakVar = (hak) zk5VarB.A(emvVar, 1, fak.a, hakVar);
                        i2 |= 2;
                        break;
                    case 2:
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        dG = zk5VarB.G(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        dG2 = zk5VarB.G(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        strJ = zk5VarB.j(emvVar, 5);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = strJ2;
            hakVar2 = hakVar4;
            strB = strJ;
            i = i2;
            d = dG;
            d2 = dG2;
        }
        hak hakVar5 = hakVar;
        zk5VarB.a(emvVar);
        return new iak(i, hakVar2, hakVar5, str, d, d2, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iak iakVar = (iak) obj;
        iakVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        fak fakVar = fak.a;
        bl5VarB.k(emvVar, 0, fakVar, iakVar.a);
        bl5VarB.k(emvVar, 1, fakVar, iakVar.b);
        bl5VarB.p(emvVar, 2, iakVar.c);
        bl5VarB.l(emvVar, 3, iakVar.d);
        bl5VarB.l(emvVar, 4, iakVar.e);
        bl5VarB.p(emvVar, 5, iakVar.f);
        bl5VarB.a(emvVar);
    }
}
