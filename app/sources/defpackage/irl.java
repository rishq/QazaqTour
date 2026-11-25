package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class irl implements zhe {
    public static final irl a;
    private static final emv descriptor;

    static {
        irl irlVar = new irl();
        a = irlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.CustomDetailsRoute", irlVar, 4);
        qjqVar.k("mapLocalId", false);
        qjqVar.k("mapRemoteId", false);
        qjqVar.k("loadConfig", false);
        qjqVar.k("entryPoint", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = krl.f;
        ojj ojjVar = ojj.a;
        return new egh[]{cn3.V(ojjVar), cn3.V(ojjVar), xvhVarArr[2].getValue(), xvhVarArr[3].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qd0 qd0Var;
        Long l;
        int i;
        v77 v77Var;
        Long l2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = krl.f;
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l3 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            Long l4 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            v77 v77Var2 = (v77) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            qd0Var = (qd0) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            l = l4;
            i = 15;
            v77Var = v77Var2;
            l2 = l3;
        } else {
            boolean z = true;
            int i2 = 0;
            qd0 qd0Var2 = null;
            Long l5 = null;
            v77 v77Var3 = null;
            Long l6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l6 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    l5 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    v77Var3 = (v77) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), v77Var3);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    qd0Var2 = (qd0) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), qd0Var2);
                    i2 |= 8;
                }
            }
            qd0Var = qd0Var2;
            l = l5;
            i = i2;
            v77Var = v77Var3;
            l2 = l6;
        }
        zk5VarB.a(emvVar);
        return new krl(i, l2, l, v77Var, qd0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        krl krlVar = (krl) obj;
        krlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = krl.f;
        ojj ojjVar = ojj.a;
        bl5VarB.q(emvVar, 0, ojjVar, krlVar.b);
        bl5VarB.q(emvVar, 1, ojjVar, krlVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), krlVar.d);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), krlVar.e);
        bl5VarB.a(emvVar);
    }
}
