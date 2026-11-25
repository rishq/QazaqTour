package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class laq implements zhe {
    public static final laq a;
    private static final emv descriptor;

    static {
        laq laqVar = new laq();
        a = laqVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.domain.photostory.nav.PhotoStoryKey", laqVar, 3);
        qjqVar.k("slug", false);
        qjqVar.k("placeholder", true);
        qjqVar.k("source", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, cn3.V(naq.a), qaq.d[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        am0 am0Var;
        int i;
        paq paqVar;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qaq.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            paqVar = (paq) ut3Var.l(emvVar, 1, naq.a);
            am0Var = (am0) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            am0 am0Var2 = null;
            paq paqVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    paqVar2 = (paq) zk5VarB.l(emvVar, 1, naq.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    am0Var2 = (am0) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), am0Var2);
                    i2 |= 4;
                }
            }
            am0Var = am0Var2;
            i = i2;
            paqVar = paqVar2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new qaq(i, strB, paqVar, am0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qaq qaqVar = (qaq) obj;
        qaqVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = qaq.d;
        String str = qaqVar.a;
        am0 am0Var = qaqVar.c;
        paq paqVar = qaqVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || paqVar != null) {
            bl5VarB.q(emvVar, 1, naq.a, paqVar);
        }
        if (bl5VarB.e(emvVar) || am0Var != am0.ForYou) {
            bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), am0Var);
        }
        bl5VarB.a(emvVar);
    }
}
