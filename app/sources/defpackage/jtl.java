package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jtl implements zhe {
    public static final jtl a;
    private static final emv descriptor;

    static {
        jtl jtlVar = new jtl();
        a = jtlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.Settings", jtlVar, 1);
        qjqVar.k("child", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) ltl.c[0].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ier ierVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ltl.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            ierVar = (ier) ((ut3) zk5VarB).l(emvVar, 0, (egh) xvhVarArr[0].getValue());
        } else {
            ier ierVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ierVar2 = (ier) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 = 1;
                }
            }
            ierVar = ierVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ltl(i, ierVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ltl ltlVar = (ltl) obj;
        ltlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, (egh) ltl.c[0].getValue(), ltlVar.b);
        bl5VarB.a(emvVar);
    }
}
