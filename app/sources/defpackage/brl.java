package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class brl implements zhe {
    public static final brl a;
    private static final emv descriptor;

    static {
        brl brlVar = new brl();
        a = brlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.Community", brlVar, 2);
        qjqVar.k("selectedTab", false);
        qjqVar.k("fragment", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = drl.d;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        n85 n85Var;
        tb5 tb5Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = drl.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tb5Var = (tb5) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            n85Var = (n85) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            n85 n85Var2 = null;
            tb5 tb5Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    tb5Var2 = (tb5) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), tb5Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    n85Var2 = (n85) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            n85Var = n85Var2;
            tb5Var = tb5Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new drl(i, tb5Var, n85Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        drl drlVar = (drl) obj;
        drlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = drl.d;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), drlVar.b);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), drlVar.c);
        bl5VarB.a(emvVar);
    }
}
