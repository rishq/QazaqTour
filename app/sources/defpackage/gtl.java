package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gtl implements zhe {
    public static final gtl a;
    private static final emv descriptor;

    static {
        gtl gtlVar = new gtl();
        a = gtlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.Saved", gtlVar, 2);
        qjqVar.k("selectedTab", true);
        qjqVar.k("loadConfig", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = itl.d;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qzi qziVar;
        qnl qnlVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = itl.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            qnlVar = (qnl) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            qziVar = (qzi) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            qzi qziVar2 = null;
            qnl qnlVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    qnlVar2 = (qnl) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), qnlVar2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    qziVar2 = (qzi) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            qziVar = qziVar2;
            qnlVar = qnlVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new itl(i, qnlVar, qziVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        itl itlVar = (itl) obj;
        itlVar.getClass();
        qzi qziVar = itlVar.c;
        qnl qnlVar = itlVar.b;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = itl.d;
        if (bl5VarB.e(emvVar) || qnlVar != qnl.Lists) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), qnlVar);
        }
        if (bl5VarB.e(emvVar) || qziVar != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), qziVar);
        }
        bl5VarB.a(emvVar);
    }
}
